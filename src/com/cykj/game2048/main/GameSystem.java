package com.cykj.game2048.main;


import com.cykj.game2048.Board.Ranking;
import com.cykj.game2048.database.DataManager;
import com.cykj.game2048.database.DatabaseManager;
import com.cykj.game2048.gamemanager.GameManager;
import com.cykj.game2048.time.CountdownListener;
import com.cykj.game2048.time.TimeModeManager;
import com.cykj.game2048.user.UserManager;
import com.cykj.game2048.util.Common;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/**
 * @className: GameSystem
 * @author: ahatc
 * @date: 2025/7/29 08:24
 * @version: 1.0
 * @description: 游戏系统
 */

public class GameSystem{
    UserManager userManager;
    GameManager gameManager;
    DataManager dataManager =  new DataManager();
    boolean isUndo;
    boolean isSave = false;
    boolean isTime = false;
    int count;
    int recordId = -1;
    private static final Set<String> VALID_COMMANDS;
    private CountdownListener listener;

    static {
        // 临时集合用于添加元素
        Set<String> tempCommands = new HashSet<>();
        tempCommands.add("w"); // 向上
        tempCommands.add("s"); // 向下
        tempCommands.add("a"); // 向左
        tempCommands.add("d"); // 向右
        tempCommands.add("q"); // 退出
        tempCommands.add("t"); //撤销
        // 转为不可变集合，防止后续被修改
        VALID_COMMANDS = Collections.unmodifiableSet(tempCommands);
    }

    public GameSystem() {
        userManager = new UserManager();
    }

    /**
    * @Author Ahtac
    * @Description
    * @Date 06:07
    * @Param []
    * @return void
    **/
    public void run(){
        System.out.println("---------欢迎进入2048小游戏----------");
        System.out.println("------------Gook luck--------------");

        loginAndRegistration();

        while(true){
            //打印菜单栏
            System.out.println("1-开始新游戏");
            System.out.println("2-继续上次游戏");
            System.out.println("3-查看排行榜");
            System.out.println("4-游戏介绍");
            System.out.println("5-退出游戏");

            int temp = Common.sc.nextInt();
            //判断用户输入
            switch (temp){

                case 1:
                    System.out.println("1-普通模式  2-限时模式");
                    int choice = Common.sc.nextInt();
                    //判断选择模式
                    switch(choice){
                        case 1:
                            newGameGeneral();
                            break;
                        case 2:
                            newGameTiming();
                            break;
                    }
                    break;

                case 2:
                    if (!continueGame()){
                        continue;
                    }
                    break;
                //System.out.println("继续游戏"）;

                case 3:
                    showRanking();
                    break;

                case 4:
                    showGameInformation();
                    break;

                case 5:
                    exitGame();
                    break;

            }
        }
    }

    /**
    * @Author Ahtac
    * @Description 显示游戏信息
    * @Date 06:08
    * @Param []
    * @return void
    **/
    public void showGameInformation(){
        System.out.println("-------欢迎进入2048游戏介绍------");
        gameManager.gameIntroduction();
    }


    /**
    * @Author Ahtac
    * @Description 显示游戏排行榜
    * @Date 06:09
    * @Param []
    * @return void
    **/
    public void showRanking(){
        System.out.println("-------欢迎进入2048游戏排行榜------");
        Ranking ranking = new Ranking();
        ranking.printRanking();
    }

    /**
    * @Author Ahtac
    * @Description 普通模式新游戏
    * @Date 06:09
    * @Param []
    * @return void
    **/
    public void newGameGeneral(){
        Common.isTimingmode = false;
        Common.isContinueGame = false;
        System.out.println("------游戏开始------");
        dataManager.initGameRecord(userManager.getAccount(), dataManager.getUserIdbyAccount(userManager.getAccount()));
        gameManager.Initialize();



        gameMain();
    }

    /**
    * @Author Ahtac
    * @Description 计时模式新游戏
    * @Date 06:09
    * @Param []
    * @return void
    **/
    public void newGameTiming(){
        isTime = false;
        Common.isContinueGame = false;
        System.out.println("------游戏开始------");
        dataManager.initGameRecord(userManager.getAccount(), dataManager.getUserIdbyAccount(userManager.getAccount()));
        gameManager.Initialize();

        timingMode();

        gameMain();
    }

    /**
    * @Author Ahtac
    * @Description 继续游戏
    * @Date 06:09
    * @Param []
    * @return boolean
    **/
    public boolean continueGame(){
        //更改游戏状态是继续游戏
        Common.isContinueGame = true;
        // 显示游戏记录
        if(!gameManager.showGameRecord(dataManager, userManager)){
            return false;
        }

        System.out.println("请输入你要继续玩的记录id编号");

        // 检查输入是否为有效整数
        while (true) {
            if (Common.sc.hasNextInt()) {
                recordId = Common.sc.nextInt();
                if (!dataManager.isRecordExists(userManager.getAccount(), recordId)) {
                    System.out.println("该记录ID不存在，请重新选择");
                    continue;
                }
                // 清除缓冲区的换行符
                Common.sc.nextLine();
                break;
            } else {
                System.out.println("输入无效，请输入有效的整数ID：");
                // 清空无效输入
                Common.sc.next();
            }

        }

        //获取上次游戏网格
        gameManager.getContinueGameGrid(dataManager, userManager, recordId);
        //正式开始游戏
        gameMain();
        return true;
    }

    /**
    * @Author Ahtac
    * @Description 退出游戏
    * @Date 06:10
    * @Param []
    * @return void
    **/
    public void exitGame(){
        dataManager.setScore(userManager.getAccount(),gameManager.getCurrectScore());
        System.out.println("是否保存当前游戏记录 1-保存  2-不保存");
        int temp =  Common.sc.nextInt();
        //是否保存游戏
        switch (temp){
            case 1:
                saveGame(); //保存游戏
                break;
            case 2:
                noSaveGame(); //不保存游戏
                break;
        }
        exitSystem();
    }

    /**
    * @Author Ahtac
    * @Description 保存游戏
    * @Date 06:11
    * @Param []
    * @return void
    **/
    public void saveGame(){
        gameManager.saveCurrentGameGrid(dataManager,userManager,recordId);
        dataManager.setScore(userManager.getAccount(),gameManager.getCurrectScore());
        System.out.println("保存成功");
        isSave = true;
    }

    /**
    * @Author Ahtac
    * @Description 不保存游戏
    * @Date 06:11
    * @Param []
    * @return void
    **/
    public void noSaveGame(){
        dataManager.setIsover(userManager.getAccount(),recordId); //将游戏模式设置为已结束
    }

    /**
    * @Author Ahtac
    * @Description 设置撤销
    * @Date 06:11
    * @Param []
    * @return void
    **/
    public void setUndo(){
        count++;
        if (count<=3){
            gameManager.undo(dataManager.getUserIdbyAccount(userManager.getAccount()),recordId);
            isUndo = true;
        }else{
            System.out.println("撤销次数达上限");
        }
    }

    /**
    * @Author Ahtac
    * @Description 游戏主程序
    * @Date 06:12
    * @Param []
    * @return void
    **/
    public void gameMain(){
        count = 0;
        while(true){
            //重置撤销状态
            isUndo = false;
            //打印游戏网格
            gameManager.printGameGird();
            System.out.println("当前分数"+gameManager.getCurrectScore());
            if(Common.isContinueGame){
                System.out.println("最大分数"+gameManager.getMaxScore(userManager));
            }

            System.out.println("请输入方向 W-向上 S-向下 A-向左 D-向右");
            System.out.println("输入q-退出游戏 t-撤销操作（只允许撤销一步 一局最多使用三次）");
            String direction = Common.sc.next().toLowerCase(); // 统一转为小写
            if (!VALID_COMMANDS.contains(direction)) {
                System.out.println("无效输入，请重新输入方向（W/S/A/D）或操作（q/c）");
                continue;
            }


            switch (direction){
                case "q":
                    exitGame();
                    break;
                case "t":
                    setUndo();
                    break;
            }

            if(isSave){
                break;
            }
            if (isTime){
                System.out.println("游戏结束，最终得分"+gameManager.getCurrectScore());
                break;
            }
            gameManager.controlDirection(direction,userManager,recordId, dataManager.getUserIdbyAccount(userManager.getAccount()));

            if(!gameManager.isFull() && !isUndo){
                gameManager.createNumberAndPutGrid();
            }
            //gameManager.addScore(userManager.getAccount(), dataManager.getCurrectRecordId(userManager.getAccount()),recordId);



            if(gameManager.isUpdateMaxScore(userManager,recordId)){
                dataManager.updateMaxScore(userManager.getAccount(),gameManager.getCurrectScore());
            }


            //dataManager.setMaxScoreAndScore(userManager.getAccount(),  gameManager.getCurrectScore());
            if(gameManager.isGameOver()){
                System.out.println("游戏结束 本次游戏最高分"+gameManager.getCurrectScore());
                break;
            }

        }

    }


    /**
    * @Author Ahtac
    * @Description 用户选择登陆注册
    * @Date 06:16
    * @Param []
    * @return void
    **/
    public void loginAndRegistration(){
        boolean flag;
        while(true){
            System.out.println("请选择 1-登陆游戏 2-注册游戏 3-退出游戏");
            flag = false;
            int userChoice = Common.sc.nextInt();
            switch(userChoice){
                case 1:
                    if(userManager.login(dataManager)){
                        gameManager = new GameManager(userManager,recordId);
                        flag = true;
                    }
                    break;
                case 2:
                    if(userManager.register(dataManager)){
                        dataManager.initRankingTable(userManager.getAccount());
                    }
                    break;
                case 3:
                    System.exit(0);
            }
            if (flag){
                break;
            }
        }
    }

    /**
    * @Author Ahtac
    * @Description 退出游戏系统
    * @Date 06:16
    * @Param []
    * @return void
    **/
    public void exitSystem(){
        DatabaseManager.closeConnection();//断开服务器连接
        Common.sc.close();
        System.out.println("退出成功");
        System.exit(0);
    }

    /**
    * @Author Ahtac
    * @Description
    * @Date 06:17
    * @Param []
    * @return void
    **/
    public void timingMode() {
        TimeModeManager timer = new TimeModeManager(userManager, dataManager, new CountdownListener() {
            @Override
            public void onOver() {
                isTime = true;
            }
        });
        timer.setTotalSecond(10);
        timer.start();
    }
}
