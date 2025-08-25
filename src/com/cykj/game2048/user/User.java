package com.cykj.game2048.user;


/**
 * @className: User
 * @author: ahatc
 * @date: 2025/7/29 08:49
 * @version: 1.0
 * @description: 用户类
 */

public class User{

    private String account;
    private String password;


    public  String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public  String getAccount() {
        return account;
    }

    public void setAccount(String account) {
        this.account = account;
    }
}
