package com.haiyu.market.entity;

public class Person {

    private String name;
    private String phone;

    public Person() {
    }

    public Person(String name, String phone) {
        this.name = name;
        this.phone = phone;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getPhone() {
        return phone;
    }

    public void printInfo() {
        System.out.println("姓名：" + name);
        System.out.println("电话：" + phone);
    }
}

