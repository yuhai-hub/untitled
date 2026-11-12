package com.haiyu.market1;

import java.util.Scanner;

public class Main {
    public static User[] users = new User[10];    //建立用户数组
    public static int userCount = 0;    //用户数量
    public static User currentLoginUser = null;   //当前用户
    public static BookItem[] bookItems = new BookItem[10];   //建立二手书数组
    public static int bookItemCount = 0;   //二手书数量
    public static BikeItem[] bikeItems = new BikeItem[10];   //建立自行车数组
    public static int bikeItemCount = 0;   //自行车数量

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
                            for (int i = 0; i < userCount; i++) {
                                if (users[i].getUsername().equals(username) && users[i].getPassword().equals(password)) {
                                    System.out.println("登录成功！欢迎您：" + users[i].getUsername());
                                    currentLoginUser = users[i];  //把当前用户保存起来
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
                                users[userCount] = newUser;    //把新用户保存到用户数组中
                                userCount++;    //用户数量加一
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
                                bookItems[bookItemCount] = bookItem;
                                bookItemCount++;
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
                                bikeItems[bikeItemCount] = bikeItem;
                                bikeItemCount++;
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
                                for (int i = 0; i < bookItemCount; i++) {
                                    hasBookItems = true;
                                    bookItems[i].showItem();
                                }
                                if (!hasBookItems) {
                                    System.out.println("目前没有发布任何二手书。");
                                }
                                break;
                            case 2:
                                System.out.println("===所有发布的二手自行车===");
                                boolean hasBikeItems = false;
                                for (int i = 0; i < bikeItemCount; i++) {
                                    hasBikeItems = true;
                                    bikeItems[i].showItem();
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
                                for (int i = 0; i < bookItemCount; i++) {
                                    if (bookItems[i].getSeller().equals(currentLoginUser.getUsername())) {
                                        hasMyBookItems = true;
                                        bookItems[i].showItem();
                                        break;
                                    }
                                }
                                if (!hasMyBookItems) {
                                    System.out.println("您还没有发布任何二手书。");
                                }
                                break;
                            case 2:
                                System.out.println("===我的二手自行车===");
                                boolean hasMyBikeItems = false;
                                for (int i = 0; i < bikeItemCount; i++) {
                                    if (bikeItems[i].getSeller().equals(currentLoginUser.getUsername())) {
                                        hasMyBikeItems = true;
                                        bikeItems[i].showItem();
                                        break;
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
