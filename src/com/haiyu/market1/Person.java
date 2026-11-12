package com.haiyu.market1;

public class Person {
    private String name;
    private String phone;
    public Person(){
    }
    public Person(String name,String phone){
        this.name=name;
        this.phone=phone;
    }
    public void printInfo(){
        System.out.println("你的真实姓名是："+name);
        System.out.println("你的手机号是："+phone);
    }
    public void setName(String name){
        this.name=name;
    }
    public String getName(){
        return name;
    }
    public void setPhone(String phone){
        this.phone=phone;
    }
    public String getPhone(){
        return phone;
    }
}
