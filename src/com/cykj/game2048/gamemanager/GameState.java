package com.cykj.game2048.gamemanager;


import com.cykj.game2048.util.Common;

/**
 * @className: GameState
 * @author: ahatc
 * @date: 2025/7/29 08:46
 * @version: 1.0
 * @description: 游戏状态类 继承游戏控制类
 */

public class GameState{

    private int[][] gameGrid = new int[Common.gridSize][Common.gridSize];
    private int currentScore;

    /**
    * @Author Ahtac
    * @Description 保存当前游戏状态
    * @Date 05:51
    * @Param [currentGameGrid, currentScore]
    * @return
    **/
    public GameState(int[][] currentGameGrid, int currentScore){

        for(int row = 0; row< currentGameGrid.length; row++){
            for(int col = 0; col< currentGameGrid[row].length; col++){
                this.gameGrid[row][col] = currentGameGrid[row][col];
            }
        }

        this.currentScore = currentScore;
    }

    public int[][] getGameGrid() {
        return gameGrid;
    }


    public int getStateScore() {
        return currentScore;
    }
}

