package com.example.cashregisterapp;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AlertDialog;

import com.example.cashregisterapp.data.AppData;
import com.example.cashregisterapp.model.Product;
import com.example.cashregisterapp.model.PurchaseHistory;
import com.example.cashregisterapp.ui.ProductListAdapter;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Locale;

public class MainActivity extends AppCompatActivity {

    private TextView tvSelectedProduct, tvQuantity, tvTotal;
    private ListView listProducts;
    private Button btnBuy, btnManager;

    private Product selectedProduct = null;
    private String enteredQty = "0";

    private ArrayList<Product> products;
    private ProductListAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        tvSelectedProduct = findViewById(R.id.tvSelectedProduct);
        tvQuantity = findViewById(R.id.tvQuantity);
        tvTotal = findViewById(R.id.tvTotal);
        listProducts = findViewById(R.id.listProducts);
        btnBuy = findViewById(R.id.btnBuy);
        btnManager = findViewById(R.id.btnManager);

        // Safety check (prevents crashes if layout-land missing IDs)
        if (tvSelectedProduct == null || tvQuantity == null || tvTotal == null
                || listProducts == null || btnBuy == null || btnManager == null) {
            Toast.makeText(this,
                    "Missing view IDs in layout. Check layout + layout-land activity_main.xml",
                    Toast.LENGTH_LONG).show();
            finish();
            return;
        }

        tvSelectedProduct.setText("");
        tvQuantity.setText("0");
        tvTotal.setText("0.00");

        products = AppData.get().products;
        if (products == null) {
            Toast.makeText(this, "Products not initialized (AppData).", Toast.LENGTH_LONG).show();
            finish();
            return;
        }

        adapter = new ProductListAdapter(this, products);
        listProducts.setAdapter(adapter);

        // Select product from list
        listProducts.setOnItemClickListener((parent, view, position, id) -> {
            selectedProduct = products.get(position);
            tvSelectedProduct.setText(selectedProduct.getName());

            Toast.makeText(this, "Selected: " + selectedProduct.getName(), Toast.LENGTH_SHORT).show();

            updateTotal();
        });

        wireKeypad();

        btnBuy.setOnClickListener(v -> doBuy());

        // ManagerActivity is in SAME package (root) so no import needed
        btnManager.setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, ManagerActivity.class)));

        TextView tvProductTypeLabel = findViewById(R.id.tvProductTypeLabel);

        tvProductTypeLabel.setOnClickListener(v -> showProductPicker());
    }

    @Override
    protected void onResume() {
        super.onResume();

        products = AppData.get().products;

        if (adapter != null) {
            adapter.notifyDataSetChanged();
        }
    }

    private void wireKeypad() {
        int[] ids = new int[]{
                R.id.btn0, R.id.btn1, R.id.btn2, R.id.btn3, R.id.btn4,
                R.id.btn5, R.id.btn6, R.id.btn7, R.id.btn8, R.id.btn9
        };

        View.OnClickListener numberListener = v -> {
            Button b = (Button) v;
            String digit = b.getText().toString();

            if (enteredQty.equals("0")) enteredQty = "";
            enteredQty += digit;

            tvQuantity.setText(enteredQty);
            updateTotal();
        };

        for (int id : ids) {
            View btn = findViewById(id);
            if (btn != null) btn.setOnClickListener(numberListener);
        }

        View clearBtn = findViewById(R.id.btnClear);
        if (clearBtn != null) {
            clearBtn.setOnClickListener(v -> {
                enteredQty = "0";
                tvQuantity.setText("0");
                tvTotal.setText("0.00");
            });
        }
    }

    private void updateTotal() {
        if (selectedProduct == null || enteredQty == null || enteredQty.trim().isEmpty()
                || enteredQty.equals("0")) {
            tvTotal.setText("0.00");
            return;
        }

        try {
            int qty = Integer.parseInt(enteredQty);
            double total = qty * selectedProduct.getPrice();
            tvTotal.setText(String.format(Locale.US, "%.2f", total));
        } catch (Exception e) {
            tvTotal.setText("0.00");
        }
    }

    private void doBuy() {
        if (selectedProduct == null || enteredQty == null || enteredQty.trim().isEmpty()
                || enteredQty.equals("0")) {
            Toast.makeText(this, "All fields are required!", Toast.LENGTH_SHORT).show();
            return;
        }

        int qty;
        try {
            qty = Integer.parseInt(enteredQty);
        } catch (Exception e) {
            Toast.makeText(this, "Invalid quantity", Toast.LENGTH_SHORT).show();
            return;
        }

        if (qty > selectedProduct.getQuantity()) {
            Toast.makeText(this, "Not enough quantity in the stock!!!", Toast.LENGTH_SHORT).show();
            return;
        }

        double total = qty * selectedProduct.getPrice();
        selectedProduct.setQuantity(selectedProduct.getQuantity() - qty);

        String date = new SimpleDateFormat("EEE MMM dd HH:mm:ss z yyyy", Locale.US)
                .format(new Date());

        AppData.get().history.add(new PurchaseHistory(
                selectedProduct.getName(), qty, total, date
        ));

        Toast.makeText(this,
                "Thank You for your purchase\nYour purchase is " + qty + " " +
                        selectedProduct.getName() + " for " + String.format(Locale.US, "%.2f", total),
                Toast.LENGTH_LONG).show();

        // reset
        selectedProduct = null;
        enteredQty = "0";
        tvSelectedProduct.setText("");
        tvQuantity.setText("0");
        tvTotal.setText("0.00");
        adapter.notifyDataSetChanged();
    }

    private void showProductPicker() {
        ArrayList<Product> liveProducts = AppData.get().products;

        if (liveProducts == null || liveProducts.isEmpty()) {
            Toast.makeText(this, "No products available", Toast.LENGTH_SHORT).show();
            return;
        }

        String[] names = new String[liveProducts.size()];
        for (int i = 0; i < liveProducts.size(); i++) {
            names[i] = liveProducts.get(i).getName();
        }

        new AlertDialog.Builder(this)
                .setTitle("Select Product Type")
                .setItems(names, (dialog, which) -> {
                    selectedProduct = liveProducts.get(which);
                    tvSelectedProduct.setText(selectedProduct.getName());
                    updateTotal();
                })
                .setNegativeButton("Cancel", null)
                .show();
    }
}