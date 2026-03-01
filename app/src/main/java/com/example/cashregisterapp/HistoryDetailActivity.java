package com.example.cashregisterapp;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.TextView;

import com.example.cashregisterapp.data.AppData;
import com.example.cashregisterapp.model.PurchaseHistory;

import java.util.Locale;

public class HistoryDetailActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_history_detail);

        int index = getIntent().getIntExtra("index", -1);
        TextView tvDetail = findViewById(R.id.tvDetail);

        if (index >= 0 && index < AppData.get().history.size()) {
            PurchaseHistory h = AppData.get().history.get(index);

            String text =
                    "Product: " + h.getName() + "\n" +
                            "Quantity: " + h.getQuantity() + "\n" +
                            "Total Price: " + String.format(Locale.US,"%.2f", h.getTotalPrice()) + "\n" +
                            "Purchase Date: " + h.getPurchaseDate();

            tvDetail.setText(text);
        } else {
            tvDetail.setText("No details found.");
        }
    }
}