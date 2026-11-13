package com.haiyu.market1;

import java.util.Scanner;
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static List<User> users = new ArrayList<>(); //用户列表
    public static User currentLoginUser = null; //当前登录用户
    public static List<BookItem> bookItems = new ArrayList<>(); //二手书列表
    public static List<BikeItem> bikeItems = new ArrayList<>(); //自行车列表

    public static void main(String[] args) {
        String savedUsername = "";    //保存用户名
        String savedPassword = "";    //保存密码
        while (true) {
            Scanner sc = new Scanner(System.in);
            System.out.println("\n=== 欢迎来到校园二手交易平台 ===");
            System.out.println("1.登录/注册");
            System.out.println("2.发布商品");
            System.out.println("3.搜索商品");
            System.out.println("4.个人中心");
            System.out.println("5.退出系统");
            System.out.println("请输入你的选择：");
            int choice = sc.nextInt();
            switch (choice) {
                case 1:
                    System.out.println("1.登录");
                    System.out.println("2.注册");
                    System.out.println("请输入你的选择：");
                    int choice2 = sc.nextInt();
                    switch (choice2) {
                        case 1:
                            System.out.println("请输入你的用户名:");
                            String username = sc.next();
                            System.out.println("请输入你的密码:");
                            String password = sc.next();
                            boolean isLoginSuccess = false;    //登录成功标志
                            for (User user : users) {
                                if (user.getUsername().equals(username) && user.getPassword().equals(password)) {
                                    System.out.println("登录成功！欢迎您：" + user.getUsername());
                                    currentLoginUser = user;  //把当前用户保存起来
                                    isLoginSuccess = true;    //登录成功
                                    break;
                                }
                            }
                            if (!isLoginSuccess) {
                                System.out.println("登录失败！用户名或密码错误。");
                            }
                            break;
                        case 2:
                            System.out.println("请输入你的姓名：");
                            String name = sc.next();
                            System.out.println("请输入你的手机号：");
                            String phone = sc.next();
                            System.out.println("请输入你的用户名:");
                            String username2 = sc.next();
                            System.out.println("请输入你的密码(至少8位):");
                            String password2 = sc.next();
                            User newUser = new User(name, phone, username2, password2);
                            if (newUser.getPassword() == null) {
                                System.out.println("密码长度不能小于8位！请重新注册。");
                            } else {
                                users.add(newUser);   //把新用户保存到用户数组中
                                System.out.println("注册成功！请登录。");
                            }
                            break;
                    }
                    break;
                case 2:
                    if (currentLoginUser == null) {
                        System.out.println("请先登录！");
                        break;
                    } else {
                        System.out.println("1.发布二手书");
                        System.out.println("2.发布二手自行车");
                        System.out.println("请输入你的选择：");
                        int choice3 = sc.nextInt();
                        switch (choice3) {
                            case 1:
                                System.out.println("请输入二手书的标题：");
                                String title = sc.next();
                                System.out.println("请输入二手书的价格：");
                                double price = sc.nextDouble();
                                System.out.println("请输入二手书的简单描述：");
                                String description = sc.next();
                                BookItem bookItem = new BookItem(title, price, description, currentLoginUser.getUsername());    //创建二手书对象
                                bookItem.setSeller(currentLoginUser.getUsername());    //设置卖家
                                bookItems.add(bookItem);    //把二手书保存到二手书数组中
                                System.out.println("发布成功！请查看个人中心->我的二手书。");
                                break;
                            case 2:
                                System.out.println("请输入二手自行车的标题：");
                                String title2 = sc.next();
                                System.out.println("请输入二手自行车的价格：");
                                double price2 = sc.nextDouble();
                                System.out.println("请输入二手自行车的简单描述：");
                                String description2 = sc.next();
                                BikeItem bikeItem = new BikeItem(title2, price2, description2, currentLoginUser.getUsername());    //创建二手自行车对象
                                bikeItem.setSeller(currentLoginUser.getUsername());    //设置卖家
                                bikeItems.add(bikeItem);    //把二手自行车保存到二手自行车数组中
                                System.out.println("发布成功！请查看个人中心->我的二手自行车。");
                                break;
                        }
                        break;  //跳出发布商品的switch语句
                    }
                case 3:
                    if (currentLoginUser == null) {
                        System.out.println("请先登录！");
                        break;
                    } else {
                        System.out.println("1.搜索二手书");
                        System.out.println("2.搜索二手自行车");
                        System.out.println("请输入你的选择：");
                        int choice4 = sc.nextInt();
                        switch (choice4) {
                            case 1:
                                System.out.println("===所有发布的二手书===");
                                boolean hasBookItems = false;
                                for (BookItem bookItem : bookItems) {
                                    hasBookItems = true;
                                    bookItem.showItem();
                                }
                                if (!hasBookItems) {
                                    System.out.println("目前没有发布任何二手书。");
                                }
                                break;
                            case 2:
                                System.out.println("===所有发布的二手自行车===");
                                boolean hasBikeItems = false;
                                for (BikeItem bikeItem : bikeItems) {
                                    hasBikeItems = true;
                                    bikeItem.showItem();
                                }
                                if (!hasBikeItems) {
                                    System.out.println("目前没有发布任何二手自行车。");
                                }
                                break;
                        }
                        break;  //跳出搜索商品的switch语句
                    }
                case 4:
                    if (currentLoginUser == null) {
                        System.out.println("请先登录！");
                        break;
                    } else {
                        System.out.println("1.我的二手书");
                        System.out.println("2.我的二手自行车");
                        System.out.println("请输入你的选择：");
                        int choice5 = sc.nextInt();
                        switch (choice5) {
                            case 1:
                                System.out.println("===我的二手书===");
                                boolean hasMyBookItems = false;
                                for (BookItem bookItem : bookItems) {
                                    if (bookItem.getSeller().equals(currentLoginUser.getUsername())) {
                                        hasMyBookItems = true;
                                        bookItem.showItem();
                                    }
                                }
                                if (!hasMyBookItems) {
                                    System.out.println("您还没有发布任何二手书。");
                                }
                                break;
                            case 2:
                                System.out.println("===我的二手自行车===");
                                boolean hasMyBikeItems = false;
                                for (BikeItem bikeItem : bikeItems) {
                                    if (bikeItem.getSeller().equals(currentLoginUser.getUsername())) {
                                        hasMyBikeItems = true;
                                        bikeItem.showItem();
                                    }
                                }
                                if (!hasMyBikeItems) {
                                    System.out.println("您还没有发布任何二手自行车。");
                                }
                                break;
                        }
                        break;  //跳出个人中心的switch语句
                    }
                case 5:
                    System.out.println("退出系统成功！");
                    return;
                default:
                    System.out.println("输入错误，请重新选择。");
                    break;
            }
        }
    }
}
