package com.haiyu.market1;

public class BikeItem extends Item {
    public BikeItem(){
    }
    public BikeItem(String title,double price,String description,String seller){
        super(title,price,description);
    }
    public void showItem(){
        System.out.println("自行车：" + getTitle() + "，价格：" + getPrice());
        System.out.println("自行车描述：" + getDescription());
        System.out.println("卖家：" + getSeller());
    }
}
