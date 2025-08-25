package com.cykj.game2048.util;


import com.cykj.game2048.database.DatabaseManager;

import javax.xml.crypto.Data;
import java.io.FileInputStream;
import java.util.Properties;

/**
 * @className: Util
 * @author: ahatc
 * @date: 2025/7/29 07:55
 * @version: 1.0
 * @description: 读取数据库配置文件
 */

public class Util {

    private static String driver;
    private static String url;
    private static String username;
    private static String password;


    private Util(){}

    //读取数据库配置文件 放静态代码块 只执行一次
    static {
        try{

            Properties prop = new Properties();
            FileInputStream fis = new FileInputStream("config/jdbc.properties");
            prop.load(fis);
            fis.close();


            driver = prop.getProperty("driver");
            url = prop.getProperty("url");
            username = prop.getProperty("username");
            password = prop.getProperty("password");


        }catch(Exception e){
            e.printStackTrace();
        }finally {

        }
        //加载驱动jdbc
        DatabaseManager.loadDriver();

    }


    public static String getDriver() {
        return driver;
    }

    public static String getUrl() {
        return url;
    }

    public static String getPassword() {
        return password;
    }

    public static String getUsername() {
        return username;
    }


}
