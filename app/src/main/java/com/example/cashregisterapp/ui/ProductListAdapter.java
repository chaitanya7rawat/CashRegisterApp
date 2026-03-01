package com.example.cashregisterapp.ui;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;

import com.example.cashregisterapp.model.Product;

import java.util.List;
import java.util.Locale;

public class ProductListAdapter extends ArrayAdapter<Product> {

    public ProductListAdapter(Context ctx, List<Product> items) {
        super(ctx, android.R.layout.simple_list_item_2, items);
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        View v = convertView;
        if (v == null) {
            v = LayoutInflater.from(getContext())
                    .inflate(android.R.layout.simple_list_item_2, parent, false);
        }

        Product p = getItem(position);

        TextView t1 = v.findViewById(android.R.id.text1);
        TextView t2 = v.findViewById(android.R.id.text2);

        if (p != null) {
            t1.setText(p.getName() + "   $" + String.format(Locale.US, "%.2f", p.getPrice()));
            t2.setText("Qty: " + p.getQuantity());
        }

        return v;
    }
}