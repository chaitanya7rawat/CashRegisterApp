package com.example.cashregisterapp;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import com.example.cashregisterapp.data.AppData;
import com.example.cashregisterapp.model.Product;
import com.example.cashregisterapp.model.PurchaseHistory;
import com.example.cashregisterapp.ManagerActivity;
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
    private String enteredQty = "";

    private ArrayList<Product> products;
    private ProductListAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        tvSelectedProduct.setText("");
        tvSelectedProduct = findViewById(R.id.tvSelectedProduct);
        tvQuantity = findViewById(R.id.tvQuantity);
        tvTotal = findViewById(R.id.tvTotal);

        listProducts = findViewById(R.id.listProducts);
        btnBuy = findViewById(R.id.btnBuy);
        btnManager = findViewById(R.id.btnManager);

        products = AppData.get().products;

        adapter = new ProductListAdapter(this, products);
        listProducts.setAdapter(adapter);

        listProducts.setOnItemClickListener((parent, view, position, id) -> {
            selectedProduct = products.get(position);
            if (tvSelectedProduct != null && selectedProduct != null) {
                tvSelectedProduct.setText(selectedProduct.getName());
            }
            updateTotal();
        });
        wireKeypad();

        btnBuy.setOnClickListener(v -> doBuy());

        btnManager.setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, ManagerActivity.class)));
    }

    @Override
    protected void onResume() {
        super.onResume();
        adapter.notifyDataSetChanged();
    }

    private void wireKeypad() {
        int[] ids = new int[]{
                R.id.btn0,R.id.btn1,R.id.btn2,R.id.btn3,R.id.btn4,
                R.id.btn5,R.id.btn6,R.id.btn7,R.id.btn8,R.id.btn9
        };

        View.OnClickListener numberListener = v -> {
            Button b = (Button) v;
            String digit = b.getText().toString();

            if (enteredQty.equals("0")) enteredQty = "";
            enteredQty += digit;

            tvQuantity.setText(enteredQty);
            updateTotal();
        };

        for (int id : ids) findViewById(id).setOnClickListener(numberListener);

        findViewById(R.id.btnClear).setOnClickListener(v -> {
            enteredQty = "";
            tvQuantity.setText("0");
            tvTotal.setText("0.00");
        });
    }

    private void updateTotal() {
        if (tvTotal == null) return;

        if (selectedProduct == null || enteredQty == null || enteredQty.trim().isEmpty()) {
            tvTotal.setText("0.00");
            return;
        }
        int qty;
        try {
            qty = Integer.parseInt(enteredQty);
        } catch (Exception e) {
            tvTotal.setText("0.00");
            return;
        }

        double total = qty * selectedProduct.getPrice();
        tvTotal.setText(String.format(Locale.US, "%.2f", total));
    }
    private void doBuy() {
        if (selectedProduct == null || enteredQty == null || enteredQty.trim().isEmpty()) {
            Toast.makeText(this, "All fields are required!", Toast.LENGTH_SHORT).show();
            return;
        }

        int qty = Integer.parseInt(enteredQty);

        if (qty <= 0) {
            Toast.makeText(this, "Quantity must be > 0", Toast.LENGTH_SHORT).show();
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
                        selectedProduct.getName() + " for " + String.format(Locale.US,"%.2f", total),
                Toast.LENGTH_LONG).show();

        resetUI();
        adapter.notifyDataSetChanged();
    }

    private void resetUI() {
        selectedProduct = null;
        enteredQty = "";
        tvSelectedProduct.setText("");
        tvQuantity.setText("");
        tvTotal.setText("0.00");
    }
}