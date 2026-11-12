package com.haiyu.market.entity;

public abstract class Item {
    private String title;
    private double price;

    public Item() {
    }

    public Item(String title, double price) {
        this.title = title;
        this.price = price;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getTitle() {
        return title;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public double getPrice() {
        return price;
    }

    public abstract void showItem();
}
