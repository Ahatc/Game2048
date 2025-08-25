package com.cykj.game2048.gamemanager;


import com.cykj.game2048.Board.GameBoard;
import com.cykj.game2048.util.Common;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * @className: Direction
 * @author: ahatc
 * @date: 2025/7/30 19:53
 * @version: 1.0
 * @description: TODO
 */

public class Direction{
    GameManager gameManager;
    GameBoard gameBoard;
    int[][] gameGrid;
    int thisScore ;

    public Direction(GameBoard gameBoard,int[][] gameGrid,GameManager gameManager){
        this.gameBoard = gameBoard;
        this.gameGrid = gameGrid;
        thisScore = 0;
        this.gameManager = gameManager;
    }

    /**
     * @Author Ahtac
     * @Description 方向判断
     * @Date 19:37
     * @Param [direction]
     * @return void
     **/
    public void direction(String direction,String account,int useId,int recordId){
        switch (direction){
            case "w":
                up(account,useId,recordId);
                break;
            case "s":
                down(account,useId,recordId) ;
                break;
            case "d":
                right(account,useId,recordId);
                break;
            case "a":
                left(account,useId,recordId);
                break;
        }
    }

    /**
     * @Author Ahtac
     * @Description 分数合并操作
     * @Date 23:08
     * @Param [list]
     * @return void
     **/
    public void merge(List<Integer> list,String account,int useId,int recordId){
        thisScore = 0;
        for(int i=0;i<list.size()-1;i++){
            int current = list.get(i);
            int next = list.get(i+1);
            if(current == next){
                list.set(i,current*2);
                //temp = gameBoard.getCurrectScore()+list.get(i);
                thisScore+=list.get(i);
                //gameBoard.setCurrectScore(gameManager.getCurrectScore()+list.get(i));
                list.remove(i+1);
                i--;
            }
        }

/*
        if(Common.isContinueGame){
            gameBoard.setCurrentScore(gameBoard.getCurrentScore(account,recordId)+thisScore,useId,recordId);
        }else{
            gameBoard.setCurrentScore(gameBoard.getCurrentScore(account)+thisScore,useId);
        }
*/
        gameManager.setCurrentScore(gameManager.getCurrectScore()+thisScore);

        //gameBoard.setCurrectScore(temp);
    }

/*    public void addThisScore(String account,int useId){
        gameBoard.setCurrentScore(gameBoard.getCurrentScore(account)+thisScore,useId);
    }

    public void addThisScore(String account,int useId,int recordId){

    }*/


    /**
     * @Author Ahtac
     * @Description 向上
     * @Date 23:23
     * @Param []
     * @return void
     **/
    public void up(String account,int useId,int recordId){
        ArrayList<Integer> list = null;
        for(int col=0;col<gameGrid.length;col++){
            list = collectCol(col,false);
            merge(list,account,useId,recordId);
            fillCol(col,list,false);
        }

    }

    /**
     * @Author Ahtac
     * @Description 向下
     * @Date 23:24
     * @Param []
     * @return void
     **/
    public void down(String account,int useId,int recordId){
        ArrayList<Integer> list = null;
        for(int col=0;col<gameGrid.length;col++){
            list = collectCol(col,true);
            Collections.reverse(list);
            merge(list,account,useId,recordId);
            fillCol(col,list,true);
        }
    }

    /**
     * @Author Ahtac
     * @Description 向左
     * @Date 23:24
     * @Param []
     * @return void
     **/
    public void left(String account,int useId,int recordId){
        ArrayList<Integer> list = null;
        for(int row=0;row<gameGrid.length;row++){
            list = collectRow(row,false);
            merge(list,account,useId,recordId);
            fillRow(row,list,false);
        }
    }

    /**
     * @Author Ahtac
     * @Description 向右
     * @Date 23:24
     * @Param []
     * @return void
     **/
    public void right(String account,int useId,int recordId){
        ArrayList<Integer> list = null;
        for(int row=0;row<gameGrid.length;row++){
            list = collectRow(row,true);
            Collections.reverse(list);
            merge(list,account,useId,recordId);
            fillRow(row,list,true);
        }
    }

    /**
     * @Author Ahtac
     * @Description 填充列
     * @Date 23:09
     * @Param [col, list, isReversal]
     * @return void
     **/
    public void fillCol(int col,ArrayList<Integer> list,boolean isReversal){
        for(int row=0;row<gameGrid.length;row++){
            gameGrid[row][col] = 0;
        }

        int startRow = isReversal? (gameGrid.length-list.size()):0;
        for(int i=0;i < list.size();i++){
            int row = startRow + i;
            gameGrid[row][col] = list.get(i);
        }
    }

    /**
     * @Author Ahtac
     * @Description 填充行
     * @Date 23:09
     * @Param [row, list, isReversal]
     * @return void
     **/
    public void fillRow(int row,ArrayList<Integer> list,boolean isReversal){
        for(int col=0;col<gameGrid.length;col++){
            gameGrid[row][col] = 0;
        }

        int startCol = isReversal? (gameGrid.length-list.size()):0;

        for(int i=0;i < list.size();i++){
            int col = startCol + i;
            gameGrid[row][col] = list.get(i);
        }
    }

    /**
     * @Author Ahtac
     * @Description 收集列信息
     * @Date 23:09
     * @Param [col, isReversal]
     * @return java.util.ArrayList<java.lang.Integer>
     **/
    public ArrayList<Integer> collectCol(int col, boolean isReversal){
        int start = isReversal ? gameGrid.length - 1 : 0;
        int end = isReversal ? -1 : gameGrid.length ;
        int step = isReversal ? -1 : 1;
        ArrayList<Integer> listCol = new ArrayList<>();

        for(int i=start;i!=end;i+=step){
            if(gameGrid[i][col] != 0){
                listCol.add(gameGrid[i][col]);
            }
        }
        return listCol;
    }

    /**
     * @Author Ahtac
     * @Description  收集行信息
     * @Date 23:09
     * @Param [row, isReversal]
     * @return java.util.ArrayList<java.lang.Integer>
     **/
    public ArrayList<Integer> collectRow(int row, boolean isReversal){
        int start = isReversal ? gameGrid.length - 1 : 0;
        int end = isReversal ? -1 : gameGrid.length;
        int step = isReversal ? -1 : 1;
        ArrayList<Integer> listRow = new ArrayList<>();
        for(int i=start;i!=end;i+=step){
            if(gameGrid[row][i] != 0){
                listRow.add(gameGrid[row][i]);
            }
        }
        return listRow;
    }


}
