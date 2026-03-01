package com.example.cashregisterapp;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

public class ManagerActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_manager);

        Toolbar toolbar = findViewById(R.id.toolbarManager);
        setSupportActionBar(toolbar);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        // Back arrow click
        toolbar.setNavigationOnClickListener(v -> finish());

        Button btnHistory = findViewById(R.id.btnHistory);
        Button btnRestock = findViewById(R.id.btnRestock);

        btnHistory.setOnClickListener(v ->
                startActivity(new Intent(this, HistoryActivity.class)));

        btnRestock.setOnClickListener(v ->
                startActivity(new Intent(this, RestockActivity.class)));
    }
}