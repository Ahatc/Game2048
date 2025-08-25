package com.cykj.game2048.time;


import com.cykj.game2048.database.DataManager;
import com.cykj.game2048.user.UserManager;
import com.cykj.game2048.util.Common;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/**
* @className: time
* @author: ahatc
* @date: 2025/7/31 23:44
* @version: 1.0
* @description: TODO
*/

public class TimeModeManager {
    UserManager userManager;
    DataManager dataManager;
    private final ScheduledExecutorService executor = Executors.newSingleThreadScheduledExecutor();
    private int totalSeconds;
    private int remainingSeconds;
    private boolean isRunning = false;
    private CountdownListener listener;
    
    
    /**
    * @Author Ahtac
    * @Description 
    * @Date 05:52 
    * @Param [userManager, dataManager, listener]
    * @return 
    **/
    public TimeModeManager(UserManager userManager, DataManager dataManager, CountdownListener listener) {
        this.userManager = userManager;
        this.dataManager = dataManager;
        dataManager.setTimingMode(dataManager.getUserIdbyAccount(userManager.getAccount()), dataManager.getCurrectRecordId(userManager.getAccount()));
        Common.isTimingmode = true;
        this.listener = listener;

    }
    
    /**
    * @Author Ahtac
    * @Description 多线程计时
    * @Date 05:53 
    * @Param []
    * @return void
    **/
    public void start(){
        if(isRunning){return;}
        isRunning = true;
        remainingSeconds = totalSeconds;
        executor.scheduleAtFixedRate(() -> {
            if (remainingSeconds > 0) {
                //System.out.println(remainingSeconds);
                remainingSeconds--;
            } else {
                stop();
                listener.onOver();
            }
        }, 0, 1, TimeUnit.SECONDS);
    }

    /**
    * @Author Ahtac
    * @Description 停止计时
    * @Date 05:57
    * @Param []
    * @return void
    **/
    public void stop(){
        isRunning = false;
        executor.shutdown();
    }

    /**
    * @Author Ahtac
    * @Description 设置当前游戏时间
    * @Date 05:57
    * @Param [totalSecond]
    * @return void
    **/
    public void setTotalSecond(int totalSecond){
        this.totalSeconds = totalSecond;
    }


}
