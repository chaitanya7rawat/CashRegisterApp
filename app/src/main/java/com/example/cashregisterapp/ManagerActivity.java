package com.example.cashregisterapp;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

public class ManagerActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_manager);

        Button btnHistory = findViewById(R.id.btnHistory);
        Button btnRestock = findViewById(R.id.btnRestock);

        btnHistory.setOnClickListener(v ->
                startActivity(new Intent(this, HistoryActivity.class)));

        btnRestock.setOnClickListener(v ->
                startActivity(new Intent(this, RestockActivity.class)));
    }
}