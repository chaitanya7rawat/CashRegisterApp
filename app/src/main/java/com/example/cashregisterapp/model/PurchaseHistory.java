package com.example.cashregisterapp.model;

public class PurchaseHistory {
    private final String name;
    private final int quantity;
    private final double totalPrice;
    private final String purchaseDate;

    public PurchaseHistory(String name, int quantity, double totalPrice, String purchaseDate) {
        this.name = name;
        this.quantity = quantity;
        this.totalPrice = totalPrice;
        this.purchaseDate = purchaseDate;
    }

    public String getName() { return name; }
    public int getQuantity() { return quantity; }
    public double getTotalPrice() { return totalPrice; }
    public String getPurchaseDate() { return purchaseDate; }
}
