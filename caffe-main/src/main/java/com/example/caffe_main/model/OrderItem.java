package com.example.caffe_main.model;

public class OrderItem {
    private String menuItemId;
    private String name;
    private long unitPrice;
    private int qty;

    protected OrderItem() {}

    public OrderItem(String menuItemId, String name, long unitPrice, int qty) {
        this.menuItemId = menuItemId;
        this.name = name;
        this.unitPrice = unitPrice;
        this.qty = qty;
    }

    public String getMenuItemId() {
        return menuItemId;
    }

    public void setMenuItemId(String menuItemId) {
        this.menuItemId = menuItemId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public long getUnitPrice() {
        return unitPrice;
    }

    public void setUnitPrice(long unitPrice) {
        this.unitPrice = unitPrice;
    }

    public int getQty() {
        return qty;
    }

    public void setQty(int qty) {
        this.qty = qty;
    }

    public long lineTotal() {
        return unitPrice * (long) qty;
    }
}

