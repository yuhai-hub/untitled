package com.haiyu.market.entity;

public class Main {
    public static void main(String[] args) {
        System.out.println("-----用户测试-----");   //测试User
        User user = new User("张三", "12345678901", "zhangsan", "1278945");
        user.printInfo();
        User user2 = new User("李四", "12345678902", "lisi", "1257");  //测试短密码能不能设置
        user2.printInfo();
        System.out.println("-----商品测试-----");   //测试BookItem和BikeItem
        Item[] items = new Item[2];
        items[0] = new BookItem("Java从入门到精通", 30);
        items[1] = new BikeItem("山地自行车", 450);
        double total = 0;
        for (int i = 0; i < items.length; i++) {
            items[i].showItem();
            total += items[i].getPrice();
        }
        System.out.println("商品总价格为：" + total);
    }
}
