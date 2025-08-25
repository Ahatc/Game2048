package com.cykj.game2048.Board;


import com.cykj.game2048.database.DataManager;

import java.util.ArrayList;
import java.util.HashMap;

/**
 * @className: Ranking
 * @author: ahatc
 * @date: 2025/7/30 18:07
 * @version: 1.0
 * @description: TODO
 */

public class Ranking {
    DataManager dm = new DataManager();
    int limit = 2;
    HashMap<Integer, ArrayList<String>> rankingTable = dm.getRanking(limit);
    public void printRanking(){
        System.out.println("名次 用户id 账号 最高分数  时间");
        for (int i = 1;i<=limit; i++) {
            ArrayList<String> list = rankingTable.get(i);
            System.out.println("第"+i+"名"+" "+list.get(0)+"  "+list.get(1)+"   "+list.get(2)+"    "+list.get(3));
        }
    }
}
