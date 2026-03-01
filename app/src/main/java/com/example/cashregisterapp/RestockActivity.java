package com.example.cashregisterapp;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.widget.*;
import com.example.cashregisterapp.data.AppData;
import com.example.cashregisterapp.model.Product;

import java.util.ArrayList;

public class RestockActivity extends AppCompatActivity {

    private Spinner spinner;
    private EditText etQty;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_restock);

        spinner = findViewById(R.id.spinnerProducts);
        etQty = findViewById(R.id.etQty);

        ArrayList<Product> list = AppData.get().products;

        // SAFETY: products should never be null
        if (list == null) {
            Toast.makeText(this, "Product list not initialized", Toast.LENGTH_LONG).show();
            finish();
            return;
        }

        // Create default stock ONLY if empty
        if (list.isEmpty()) {
            Toast.makeText(this, "No stock found. Creating default products.", Toast.LENGTH_SHORT).show();

            Product p1 = new Product("Pante", 20.44, 10);
            Product p2 = new Product("Shoes", 10.44, 100);
            Product p3 = new Product("Hats", 5.90, 30);

            list.add(p1);
            list.add(p2);
            list.add(p3);
        }

        // Fill spinner
        ArrayList<String> names = new ArrayList<>();
        for (Product p : list) {
            names.add(p.getName());
        }

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                R.layout.item_product_spinner,
                names
        );
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinner.setAdapter(adapter);

        findViewById(R.id.btnOk).setOnClickListener(v -> onOk());
        findViewById(R.id.btnCancel).setOnClickListener(v -> finish());
    }

    private void onOk() {
        int pos = spinner.getSelectedItemPosition();
        String qtyStr = etQty.getText().toString().trim();

        // validation required in pdf
        if (pos < 0 || qtyStr.isEmpty()) {
            Toast.makeText(this, "All fields are required!", Toast.LENGTH_SHORT).show();
            return;
        }

        int addQty = Integer.parseInt(qtyStr);
        if (addQty <= 0) {
            Toast.makeText(this, "Quantity must be > 0", Toast.LENGTH_SHORT).show();
            return;
        }

        Product p = AppData.get().products.get(pos);
        p.setQuantity(p.getQuantity() + addQty);

        Toast.makeText(this, "Restocked successfully!", Toast.LENGTH_SHORT).show();
        finish();
    }
}