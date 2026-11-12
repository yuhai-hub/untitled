package com.haiyu.market1;

public class User extends Person{
    private String username;
    private String password;
    public User(){
    }
    public User(String name, String phone, String username, String password){
        super(name,phone);
        this.username=username;
        setPassword(password);
    }
    public void setUsername(String username){
        this.username=username;
    }
    public String getUsername(){
        return username;
    }
    public void setPassword(String password){
        if(password.length()<8){
            return; // 密码长度小于8位，返回
        }
        this.password=password;
    }
    public String getPassword(){
        return password;
    }
}
