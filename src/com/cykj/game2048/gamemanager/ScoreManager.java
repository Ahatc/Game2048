package com.cykj.game2048.gamemanager;


import com.cykj.game2048.util.Common;

/**
 * @className: ScoreManger
 * @author: ahatc
 * @date: 2025/7/29 08:45
 * @version: 1.0
 * @description: 分数控制类 继承游戏控制类
 */

public class ScoreManager{

    public ScoreManager(){}


    
    /**
    * @Author Ahtac
    * @Description 分数初始化
    * @Date 19:29
    * @Param [gameGrid]
    * @return void
    **/
    public void scoreInitialize(int[][] gameGrid){
        //随机生成一个2 和 一个4
        int randX = Common.rd.nextInt(Common.gridSize);
        int randY = Common.rd.nextInt(Common.gridSize);
        gameGrid[randX][randY] = getRandomNumber();

        int[] FourPositionNumber = {0,3};
        while(true){
            int randFourX =  Common.rd.nextInt(2);
            int randFourY =  Common.rd.nextInt(2);

            if(gameGrid[FourPositionNumber[randFourX]][FourPositionNumber[randFourY]] == 0){
                gameGrid[FourPositionNumber[randFourX]][FourPositionNumber[randFourY]] = getRandomNumber();
                break;
            }
        }
    }


    /**
    * @Author Ahtac
    * @Description 概率取2或4
    * @Date 19:31
    * @Param []
    * @return int
    **/
    public int getRandomNumber(){
        if(Common.rd.nextInt(10)+1 <= 9){
            return 2;
        }else{
            return 4;
        }
    }


}
