package com.haiyu.market.entity;

class BikeItem extends Item {
    public BikeItem() {
    }

    public BikeItem(String title, double price) {
        super(title, price);
    }

    @Override
    public void showItem() {
        System.out.println("二手自行车标题：" + getTitle());
        System.out.println("二手自行车价格：" + getPrice() + "（可议价）");
    }
}