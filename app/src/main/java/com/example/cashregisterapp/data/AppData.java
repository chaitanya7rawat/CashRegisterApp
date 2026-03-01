package com.example.cashregisterapp.data;

import com.example.cashregisterapp.model.Product;
import com.example.cashregisterapp.model.PurchaseHistory;
import java.util.ArrayList;

public class AppData {
    private static AppData instance;

    public final ArrayList<Product> products = new ArrayList<>();
    public final ArrayList<PurchaseHistory> history = new ArrayList<>();

    private AppData() {
        products.add(new Product("Pante", 20.44, 10));
        products.add(new Product("Shoes", 10.44, 100));
        products.add(new Product("Hats", 5.90, 30));
    }

    public static AppData get() {
        if (instance == null) instance = new AppData();
        return instance;
    }
}