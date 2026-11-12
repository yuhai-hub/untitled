package com.haiyu.market1;

public class BookItem extends Item{
    public BookItem(){
    }
    public BookItem(String title,double price,String description,String seller){
        super(title,price,description);
    }
    @Override
    public void showItem(){
        System.out.println("书名：" + getTitle() + "，价格：" + getPrice());
        System.out.println("描述：" + getDescription());
        System.out.println("卖家：" + getSeller());
    }
}
