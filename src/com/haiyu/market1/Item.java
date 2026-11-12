package com.haiyu.market1;

public abstract class Item {
    private String title;
    private double price;
    private String description;
    private String seller;

    public Item() {
    }

    public Item(String title, double price, String description) {
        this.title = title;
        this.price = price;
        this.description = description;
        this.seller = seller;
    }

    public abstract void showItem();

    public void setTitle(String title) {
        this.title = title;
    }

    public String getTitle() {
        return title;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public double getPrice() {
        return price;
    }
    public void setSeller(String seller) {
        this.seller = seller;
    }
    public String getSeller() {
        return seller;
    }
}
