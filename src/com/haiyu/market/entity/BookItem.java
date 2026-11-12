package com.haiyu.market.entity;

public class BookItem extends Item {
    public BookItem() {
    }

    public BookItem(String title, double price) {
        super(title, price);
    }

    @Override
    public void showItem() {
        System.out.println("二手书标题：" + getTitle());
        System.out.println("二手书价格：" + getPrice());
    }
}
