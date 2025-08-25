package com.cykj.game2048.Board;


import com.cykj.game2048.database.DataManager;
import com.cykj.game2048.user.User;
import com.cykj.game2048.user.UserManager;
import com.cykj.game2048.util.Common;

/**
 * @className: GameBoard
 * @author: ahatc
 * @date: 2025/7/29 08:52
 * @version: 1.0
 * @description: TODO
 */

public class GameBoard {

    int[][] grid;
    int currentScore;

    DataManager dm = new DataManager();

    public GameBoard() {
        grid = new int[Common.gridSize][Common.gridSize];
        currentScore = 0;
    }

    public GameBoard(User user) {
        grid = new int[Common.gridSize][Common.gridSize];
        currentScore = 0;
    }


    public int[][] getGrid() {

        return grid;
    }

    public int getMaxScore(User user) {
        return dm.getMaxScore(user.getAccount());
    }


/*    public int getCurrentScore(String account) {
        return dm.getCurrentScore(account);
    }*/

    public int getCurrentScore (String account,int recordId) {
        return dm.getCurrentScore(account,recordId);
    }

/*    public void setCurrentScore(int currectScore, int userId) {
        dm.setScore(dm.getAccountbyUseId(userId),currectScore);
    }*/

/*    public void setCurrentScore(int currectScore,int userId,int recordId) {
        dm.setScore(dm.getAccountbyUseId(userId),currectScore,recordId);
    }*/
}
