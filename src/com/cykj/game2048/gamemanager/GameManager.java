package com.cykj.game2048.gamemanager;


import com.cykj.game2048.Board.GameBoard;
import com.cykj.game2048.database.DataManager;
import com.cykj.game2048.main.GameSystem;
import com.cykj.game2048.user.User;
import com.cykj.game2048.user.UserManager;
import com.cykj.game2048.util.Common;

import java.util.ArrayList;
import java.util.Stack;

/**
 * @className: GameManager
 * @author: ahatc
 * @date: 2025/7/29 08:45
 * @version: 1.0
 * @description: 游戏控制类
 */

public class GameManager{

    private int[][] gameGrid;
    private GameBoard gameBoard;
    private ScoreManager scoreManager =  new ScoreManager();
    private Direction ctlDirection ;
    private Stack<GameState> gameStateStack = new Stack<>();
    private int currentScore;

    public GameManager() {
        this.gameBoard =  new GameBoard();
        gameGrid = gameBoard.getGrid();
    }

    public GameManager(UserManager user,int recordId) {
        this.gameBoard =  new GameBoard(user);
        gameGrid = gameBoard.getGrid();
        this.currentScore = gameBoard.getCurrentScore(user.getAccount(),recordId);
    }



    /**
    * @Author Ahtac
    * @Description 初始化地图
    * @Date 18:50
    * @Param []
    * @return void
    **/
    public void Initialize(){

        for(int i = 0; i < gameGrid.length; i++){
            for(int j = 0; j < gameGrid[i].length; j++){
                gameGrid[i][j] = 0;
            }
        }
        this.currentScore = 0;
        scoreManager = new ScoreManager();
        scoreManager.scoreInitialize(gameGrid);
    }

    /**
    * @Author Ahtac
    * @Description 方向控制
    * @Date 20:32
    * @Param [Direction]
    * @return void
    **/
    public void controlDirection (String Direction,User  user,int recordId,int userId) {
        saveGameStateToStack(user,recordId);
        controlNnmberOfStack();
        ctlDirection = new Direction(gameBoard,gameGrid,this);
        ctlDirection.direction(Direction, user.getAccount(),userId,recordId);
    }

/*    public void addScore(String account, int useId,int recordId){
        if(Common.isContinueGame){
            ctlDirection.addThisScore(account,useId,recordId);
        }else{
            ctlDirection.addThisScore(account,useId);
        }

    }*/

    /**
    * @Author Ahtac
    * @Description 控制栈的数量 防止栈溢出
    * @Date 05:36 
    * @Param []
    * @return void
    **/
    public void controlNnmberOfStack(){
        if(gameStateStack.size()>Common.maxStackElement ){
            gameStateStack.remove(0);
        }
    }


    /**
    * @Author Ahtac
    * @Description 创建一个数字 并放入网格
    * @Date 23:24
    * @Param []
    * @return void
    **/
    public void createNumberAndPutGrid(){
        while(true){
            int row = Common.rd .nextInt(gameGrid.length);
            int col = Common.rd .nextInt(gameGrid.length);
            if(gameGrid[row][col] == 0){
                try{
                    gameGrid[row][col] = scoreManager.getRandomNumber();
                }catch(Exception e){
                    e.printStackTrace();
                }
                break;
            }
        }

    }
    
    /**
    * @Author Ahtac
    * @Description 打印游戏介绍
    * @Date 05:37 
    * @Param []
    * @return void
    **/
    public void gameIntroduction(){
        System.out.println("2048是一款由意大利开发者Gabriele Cirulli于2014年创建的数字益智游戏，玩家通过滑动合并相同数字方块、\n目标为合成2048，其简单规则与策略性玩法衍生出40余种创新版本。\n" +
                "核心玩法与规则\n" +
                "2048游戏在4×4方格中进行，玩家通过上下左右滑动使相同数字方块碰撞合并（如2+2=4），每次滑动后空白处随机生成数字2或4。\n核心策略\n将最大数字固定于角落、避免分散合并，并规划多步叠加路径");
    }


    /**
    * @Author Ahtac
    * @Description 判断格子是否被数字填满
    * @Date 05:37 
    * @Param []
    * @return boolean
    **/
    public boolean isFull(){
        for(int i=0;i<gameGrid.length;i++){
            for(int j=0;j<gameGrid.length;j++){
                if(gameGrid[i][j] == 0){
                    return false;
                }
            }
        }
        return true;
    }
    
    /**
    * @Author Ahtac
    * @Description 判断游戏是否结束
    * @Date 05:37 
    * @Param []
    * @return boolean
    **/
    public boolean isGameOver(){
        if(!isFull()){
            return false; //没满就未结束
        }
        //检查左右
        for(int row=0;row<gameGrid.length;row++){
            for(int col=0;col<gameGrid.length-1;col++){
                if(gameGrid[row][col] == gameGrid[row][col+1]){
                    return false;
                }
            }
        }
        //检查上下
        for(int row=0;row<gameGrid.length-1;row++){
            for(int col=0;col<gameGrid.length;col++){
                if(gameGrid[row][col] == gameGrid[row+1][col]){
                    return false;
                }
            }
        }
        return true;
    }
    
    /**
    * @Author Ahtac
    * @Description 保存游戏状态到栈
    * @Date 05:38 
    * @Param [user, recordId]
    * @return void
    **/
    public void saveGameStateToStack(User user,int recordId){
        GameState currectGameState = new GameState(gameGrid,getCurrectScore());
        gameStateStack.push(currectGameState);
    }


    /**
    * @Author Ahtac
    * @Description 打印地图
    * @Date 18:50
    * @Param []
    * @return void
    **/
    public void printGameGird() {
        System.out.println("  ------------");
        for (int i = 0; i < gameGrid.length; i++) {
            System.out.print("|  ");
            for (int j = 0; j < gameGrid[i].length; j++) {
                System.out.print(gameGrid[i][j] + "  ");
            }
            System.out.println("|");
        }
        System.out.println("  ------------");
    }

    /**
    * @Author Ahtac
    * @Description 获取玩家最大分数
    * @Date 05:38 
    * @Param [user]
    * @return int
    **/
    public int  getMaxScore(User user) {
        return gameBoard.getMaxScore(user);
    }
    
    /**
    * @Author Ahtac
    * @Description 获取玩家当前分数（更新）
    * @Date 05:38 
    * @Param []
    * @return int
    **/
    public int getCurrectScore() {
        return currentScore;
/*        if(Common.isContinueGame){
            return gameBoard.getCurrentScore(user.getAccount(),recordId);
        }
        return gameBoard.getCurrentScore(user.getAccount());*/
    }
    
    /**
    * @Author Ahtac
    * @Description 设置玩家当前分数
    * @Date 05:39 
    * @Param [currentScore]
    * @return void
    **/
    public void setCurrentScore(int currentScore) {
        this.currentScore = currentScore;
    }

    public boolean isUpdateMaxScore(User user, int recordId) {
        if(getCurrectScore()>=getMaxScore(user)){
            return true;
        }
        return false;

    }
    
    /**
    * @Author Ahtac
    * @Description 撤销操作
    * @Date 05:39 
    * @Param [userId, recordId]
    * @return void
    **/
    public void undo(int userId,int recordId) {
        if(!gameStateStack.isEmpty()){
            GameState lastGameState = gameStateStack.pop();
/*            for(int i=0;i<gameGrid.length;i++){
                for(int j=0;j<gameGrid[i].length;j++){
                    this.gameGrid[i][j] = lastGameState.getGameGrid()[i][j];
                }
            }
            if(Common.isContinueGame){
                setCurrentScore(lastGameState.getStateScore());
            }else{
                setCurrentScore(lastGameState.getStateScore());
            }*/
            // 保存当前状态到栈顶（实现可连续撤销）
            gameStateStack.push(new GameState(this.gameGrid, this.currentScore));

            // 恢复状态
            this.gameGrid = lastGameState.getGameGrid();
            this.currentScore = lastGameState.getStateScore();

        }else{
            System.out.println("步数超限");
        }
    }

    /**
    * @Author Ahtac
    * @Description 保存当前分数
    * @Date 05:45
    * @Param [dataManager, userManager, recordId]
    * @return void
    **/
    public void saveCurrentGameGrid(DataManager  dataManager, UserManager userManager,int recordId) {
        if(Common.isContinueGame){
            dataManager.saveGridToDb(userManager.getAccount(),gameGrid,recordId);
        }else{
            dataManager.saveGridToDb(userManager.getAccount(),gameGrid);
        }

    }

    /**
    * @Author Ahtac
    * @Description 显示游戏网格
    * @Date 05:45
    * @Param [dataManager, userManager]
    * @return boolean
    **/
    public boolean showGameRecord(DataManager dataManager,UserManager userManager) {
        ArrayList<ArrayList<String>> listOutSide = dataManager.getGameRecord(userManager.getAccount());
        ArrayList<String> listInSide = null;
        if(listOutSide.size()!=0){
            System.out.println("记录id  游戏分数       游戏时间");
            for(int i=0;i<listOutSide.size();i++){
                listInSide = listOutSide.get(i);
                if(listInSide != null){
                    for(int j=0;j<listInSide.size();j++){
                        System.out.print("  "+listInSide.get(j)+"   ");
                    }
                }
                System.out.println();
            }
            return true;
        }else{
            System.out.println("您当前无游戏数据");
            return false;
        }

    }

    /**
    * @Author Ahtac
    * @Description 继续游戏时获取网格
    * @Date 05:51
    * @Param [dataManager, userManager, recordId]
    * @return void
    **/
    public void getContinueGameGrid(DataManager dataManager,UserManager userManager,int recordId) {

        int[][] continueGameGrid = dataManager.getGridFromDb(userManager.getAccount(),recordId);
        if(continueGameGrid == null){
            System.out.println("<UNK>");
        }
        System.out.println(continueGameGrid.length);
        for(int row=0;row<gameGrid.length;row++){
            for(int col=0;col<gameGrid[row].length;col++){
                this.gameGrid[row][col] = continueGameGrid[row][col];
            }
        }

    }

    /**
    * @Author Ahtac
    * @Description  获取网格
    * @Date 05:51
    * @Param []
    * @return int[][]
    **/
    public int[][] getGameGrid() {
        return this.gameGrid;
    }



}
