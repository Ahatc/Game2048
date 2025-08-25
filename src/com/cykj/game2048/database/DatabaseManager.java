package com.cykj.game2048.database;


import com.cykj.game2048.util.Util;
import com.mysql.cj.jdbc.Driver;

import java.sql.Connection;
import java.sql.DriverManager;

/**
 * @className: DataBaseManager
 * @author: ahatc
 * @date: 2025/7/29 08:05
 * @version: 1.0
 * @description: 数据库控制类
 */

public class DatabaseManager {
    private static Connection connection =  null;
    private DatabaseManager() {}


    public static void loadDriver() {
        try{
            Class.forName(Util.getDriver());
        }catch(Exception e){
            e.printStackTrace();
        }
    }

    /**
    * @Author Ahtac
    * @Description 获取服务器的连接
    * @Date 08:12
    * @Param []
    * @return java.sql.Connection
    **/
    public static Connection getConnection(){
        connection =  null;
        try {
            connection = DriverManager.getConnection(Util.getUrl(),Util.getUsername(),Util.getPassword());
        }catch (Exception e){
            e.printStackTrace();
        }
        return connection;
    }





    /**
    * @Author Ahtac
    * @Description 关闭服务器连接
    * @Date 08:19
    * @Param [connection]
    * @return void
    **/
    public static void closeConnection(){
        if(connection != null){
            try {
                connection.close();
            }catch (Exception e){
                e.printStackTrace();
            }
        }
    }
}
