package com.haiyu.market.entity;

public class User extends Person {
    private String username;
    private String password;

    public User(String name, String phone, String username, String password) {
        super(name, phone);
        this.username = username;
        setPassword(password);
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getUsername() {
        return username;
    }

    public void setPassword(String password) {
        if (password.length() < 6) {
            return;
        }
        this.password = password;
    }

    public String getPassword() {
        return password;
    }

    @Override
    public void printInfo() {
        super.printInfo();
        System.out.println("用户名：" + username);
        if (password == null) {
            System.out.println("密码太短，设置失败！");
        }
    }
}
