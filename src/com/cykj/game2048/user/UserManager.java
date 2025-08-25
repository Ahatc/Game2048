package com.cykj.game2048.user;


import com.cykj.game2048.database.DataManager;
import com.cykj.game2048.util.Common;

/**
 * @className: UserManager
 * @author: ahatc
 * @date: 2025/7/29 08:49
 * @version: 1.0
 * @description: 用户控制类
 */

public class UserManager extends User {


    /**
    * @Author Ahtac
    * @Description
    * @Date 09:23
    * @Param []
    * @return boolean
    **/
    public boolean login(DataManager dm) {
        System.out.println("请输入你的账号：");
        super.setAccount(Common.sc.next());
        System.out.println("请输入你的密码：");
        super.setPassword(Common.sc.next());

        //DataManager dm = new DataManager();
        if(dm.loginVerification(super.getAccount(), super.getPassword())) {
            System.out.println("登陆成功");
            return true;
        }else {
            System.out.println("账号或密码错误");
            return false;
        }
    }

    /**
    * @Author Ahtac
    * @Description 注册操作
    * @Date 06:02
    * @Param [dm]
    * @return boolean
    **/
    public boolean register(DataManager dm) {
        System.out.println("请输入你注册的账号：");
        super.setAccount(Common.sc.next());
        System.out.println("请输入你注册的密码：");
        super.setPassword(Common.sc.next());

        //DataManager dm = new DataManager();
        if(dm.registerVerification(super.getAccount())){
            dm.storeInformation(super.getAccount(), super.getPassword());
            System.out.println("注册成功");
            return true;
        }else {
            System.out.println("注册失败");
            return false;
        }
    }

}
