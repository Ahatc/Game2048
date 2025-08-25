package com.cykj.game2048.database;


import com.cykj.game2048.util.ArraysAndJson;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;

/**
* @className: DataManager
* @author: ahatc
* @date: 2025/7/29 09:00
* @version: 1.0
* @description: 数据控制类
*/

public class DataManager {
    Connection conn = DatabaseManager.getConnection();;

    public DataManager() {}

    /**
    * @Author Ahtac
    * @Description 登陆验证
    * @Date 09:19
    * @Param [username, password]
    * @return boolean
    **/
    public boolean loginVerification(String account, String password) {
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        try {
            String sql = "select * from users where account = ? and password = ?";

            pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, account);
            pstmt.setString(2, password);

            rs = pstmt.executeQuery();
            if(rs.next()){
                return true;
            }

        }catch(Exception e){
            e.printStackTrace();
        }finally {
            if(rs != null){
                try {
                    rs.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
            if(pstmt != null){
                try {
                    pstmt.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }

        }
        return false;
    }


    /**
    * @Author Ahtac
    * @Description 注册验证
    * @Date 09:36
    * @Param [account]
    * @return boolean
    **/
    public boolean registerVerification(String account) {
        ResultSet rs =  null;
        PreparedStatement pstmt = null;
        String sql = "select * from users where account = ?";
        try{
            pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, account);

            rs = pstmt.executeQuery();
            if(rs.next()){
                return false;
            }
        }catch(Exception e){
            e.printStackTrace();
        }finally {
            if(rs != null){
                try {
                    rs.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }

            }
            if(pstmt != null){
                try {
                    pstmt.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
        }
        return true;
    }



    /**
    * @Author Ahtac
    * @Description 存入信息
    * @Date 17:56
    * @Param [account, password]
    * @return void
    **/
    public void storeInformation(String account, String password) {
        PreparedStatement pstmt = null;
        String sql = "insert into users(account,password) values(?,?)";

        try{
            pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, account);
            pstmt.setString(2, password);

            pstmt.executeUpdate();

        }catch(Exception e){
            e.printStackTrace();
        }finally {
            if(pstmt != null){
                try {
                    pstmt.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
        }
    }

    /**
    * @Author Ahtac
    * @Description 继续游戏下更新当前分数
    * @Date 21:01
    * @Param [account, maxScore, recordId]
    * @return void
    **/
    public void setScore(String account, int maxScore,int recordId) {
        PreparedStatement pstmt = null;
        //String sqlMaxScore = "update game_record set max_score = ? where user_id = ? and record_id = ?";
        String sqlScore = "update game_record set score = ? where user_id = ? and record_id = ?";
        try{
            /*pstmt = conn.prepareStatement(sqlMaxScore);
            pstmt.setInt(1, maxScore);
            pstmt.setInt(2, getUserIdbyAccount(account));
            pstmt.setInt(3, getCurrectRecordId(account));
            pstmt.executeUpdate();*/

            pstmt = conn.prepareStatement(sqlScore);
            pstmt.setInt(1, maxScore);
            pstmt.setInt(2, getUserIdbyAccount(account));
            pstmt.setInt(3, recordId);
            pstmt.executeUpdate();
        }catch (Exception e){
            e.printStackTrace();
        }finally {
            if(pstmt!=null){
                try {
                    pstmt.close();
                }catch (Exception e){
                    e.printStackTrace();
                }
            }
        }
    }
    /**
    * @Author Ahtac
    * @Description 新游戏下更新当前分数
    * @Date 21:01
    * @Param [account, maxScore]
    * @return void
    **/
    public void setScore(String account, int maxScore) {
        PreparedStatement pstmt = null;
        //String sqlMaxScore = "update game_record set max_score = ? where user_id = ? and record_id = ?";
        String sqlScore = "update game_record set score = ? where user_id = ? and record_id = ?";
        try{
            /*pstmt = conn.prepareStatement(sqlMaxScore);
            pstmt.setInt(1, maxScore);
            pstmt.setInt(2, getUserIdbyAccount(account));
            pstmt.setInt(3, getCurrectRecordId(account));
            pstmt.executeUpdate();*/

            pstmt = conn.prepareStatement(sqlScore);
            pstmt.setInt(1, maxScore);
            pstmt.setInt(2, getUserIdbyAccount(account));
            pstmt.setInt(3, getCurrectRecordId(account));
            pstmt.executeUpdate();
        }catch (Exception e){
            e.printStackTrace();
        }finally {
            if(pstmt!=null){
                try {
                    pstmt.close();
                }catch (Exception e){
                    e.printStackTrace();
                }
            }
        }
    }

    /**
    * @Author Ahtac
    * @Description 新游戏下获取当前分数
    * @Date 21:02
    * @Param [account]
    * @return int
    **/
    public int getCurrentScore(String account) {
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        String sql = "select score from game_record where user_id = ? and record_id = ?";
        int score = 0;
        try{
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, getUserIdbyAccount(account));
            pstmt.setInt(2, getCurrectRecordId(account));
            rs = pstmt.executeQuery();
            if(rs.next()){
                score =  rs.getInt("score");
            }
        }catch(Exception e){
            e.printStackTrace();
        }finally {
            if(pstmt != null){
                try {
                    pstmt.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
        }
        return score;
    }
    /**
    * @Author Ahtac
    * @Description 继续游戏下获取当前分数
    * @Date 21:02
    * @Param [account, recordId]
    * @return int
    **/
    public int getCurrentScore(String account, int recordId) {
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        String sql = "select score from game_record where user_id = ? and record_id = ?";
        int score = 0;
        try{
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, getUserIdbyAccount(account));
            pstmt.setInt(2, recordId);
            rs = pstmt.executeQuery();
            if(rs.next()){
                score =  rs.getInt("score");
            }
        }catch(Exception e){
            e.printStackTrace();
        }finally {
            if(pstmt != null){
                try {
                    pstmt.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
        }
        return score;
    }

/*    public int getCurrectScore(String account) {
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        String sql = "select score from game_record where user_id = ? and record_id = ?";
        try{
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, getUserIdbyAccount(account));
            pstmt.executeQuery();
            if(rs.next()){
                return rs.getInt("score");
            }
        }catch(Exception e){
            e.printStackTrace();
        }finally {
            if(rs != null){
                try {
                    rs.close();
                }catch (SQLException e) {
                    e.printStackTrace();
                }
            }
        }
    }*/

    /**
    * @Author Ahtac
    * @Description 从数据库取出最大值
    * @Date 05:08
    * @Param [account]
    * @return int
    **/
    public int getMaxScore(String account) {
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        int maxScore = 0;
        int userId =  getUserIdbyAccount(account);
        String sql = "select MAX(score) AS highest_score from game_record  where user_id = ?";

        try{
            pstmt=conn.prepareStatement(sql);
            pstmt.setInt(1, userId);
            rs=pstmt.executeQuery();
            if(rs.next()){
                maxScore = rs.getInt("highest_score");
                //System.out.println(maxScore);
            }


        }catch (Exception e){
            e.printStackTrace();
        }finally {
            if(rs != null){
                try {
                    rs.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
            if(pstmt != null){
                try {
                    pstmt.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
        }

        return maxScore;
    }

    /**
    * @Author Ahtac
    * @Description 根据useid获取account
    * @Date 21:02
    * @Param [userId]
    * @return java.lang.String
    **/
    public String getAccountbyUseId(int userId) {
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        String account = null;
        String sql = "select account from users where user_id = ?";
        try{
            pstmt=conn.prepareStatement(sql);
            pstmt.setInt(1, userId);
            rs=pstmt.executeQuery();
            if(rs.next()){
                account =  rs.getString("account");
            }
        }catch (Exception e){
            e.printStackTrace();
        }finally {
            if(rs != null){
                try {
                    rs.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
            if(pstmt != null){
                try {
                    pstmt.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
        }
        return account;
    }

    /**
    * @Author Ahtac
    * @Description 根据userid 获取 account
    * @Date 21:03
    * @Param [account]
    * @return int
    **/
    public int getUserIdbyAccount(String account) {
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        int userId = 0;
        String sql = "select user_id from users where account = ?";
        try {
            pstmt=conn.prepareStatement(sql);
            pstmt.setString(1, account);
            rs=pstmt.executeQuery();
            if(rs.next()){
                userId = rs.getInt("user_id");
            }
            return userId;
        }catch (Exception e){
            e.printStackTrace();
        }finally {
            if(rs!=null){
                try {
                    rs.close();
                }catch (Exception e){
                    e.printStackTrace();
                }
            }
            if(pstmt!=null){
                try {
                    pstmt.close();
                }catch (Exception e){
                    e.printStackTrace();
                }
            }
        }
        return -1;
    }

    /**
    * @Author Ahtac
    * @Description 初始化排行表
    * @Date 21:03
    * @Param [account]
    * @return void
    **/
    public void initRankingTable(String account) {
        PreparedStatement pstmt = null;
        String sqlzInsertId = "insert into ranking(user_id,game_mode) values(?,?)";

        try{
            pstmt = conn.prepareStatement(sqlzInsertId);
            pstmt.setInt(1, getUserIdbyAccount(account));
            pstmt.setString(2, getCurrectGameMode(account,getCurrectRecordId(account)));
            pstmt.executeUpdate();
   //         System.out.println(pstmt.toString());

        }catch (Exception e){
            e.printStackTrace();
        }finally {
            if(pstmt != null){
                try {
                    pstmt.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
        }
    }

    /**
    * @Author Ahtac
    * @Description 从排行表中获取前limit名
    * @Date 21:03
    * @Param [limit]
    * @return java.util.HashMap<java.lang.Integer,java.util.ArrayList<java.lang.String>>
    **/
    public HashMap<Integer, ArrayList<String>> getRanking(int limit) {
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        HashMap<Integer,ArrayList<String>> ranking = new HashMap<>();

        String sql = "select user_id,update_time,max_score,game_mode from ranking order by max_score desc limit  ?";

        try{
            pstmt=conn.prepareStatement(sql);
            pstmt.setInt(1, limit);
            rs=pstmt.executeQuery();

            for(int i =1 ; rs.next() ; i++){
                ArrayList<String> list = new ArrayList<>();
                list.add(rs.getString("user_id"));
                list.add(getAccountbyUseId(rs.getInt("user_id")));
                list.add(rs.getString("max_score"));
                list.add(rs.getString("update_time"));
                list.add(rs.getString("game_mode"));
                ranking.put(i,list);;
            }

        }catch (Exception e){
            e.printStackTrace();
        }finally {
            if(pstmt != null){
                try {
                    pstmt.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
            if(rs != null){
                try {
                    rs.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
        }
        return ranking;
    }

    /**
    * @Author Ahtac
    * @Description 初始化游戏记录
    * @Date 21:04
    * @Param [account, userId]
    * @return void
    **/
    public void initGameRecord(String account, int userId) {
        PreparedStatement pstmt = null;
        String sql = "insert into game_record(user_id) values(?)";
        try{
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, userId);
            pstmt.executeUpdate();
        }catch (Exception e){
            e.printStackTrace();
        }finally {
            if(pstmt!=null){
                try {
                    pstmt.close();
                }catch (Exception e){
                    e.printStackTrace();
                }
            }
        }
    }


    /**
    * @Author Ahtac
    * @Description 同时更新排行榜中用户所得的最大分数
    * @Date 21:04
    * @Param [account, maxScore]
    * @return void
    **/
    public void updateMaxScore(String account ,int maxScore) {
        PreparedStatement pstmt = null;
        //String sql = "update game_record set score = ? where user_id = ? and record_id =?";

        String sql2 = "update ranking set max_score = ? where user_id = ?";
        try{
            /*pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, maxScore);
            pstmt.setInt(2, getUserIdbyAccount(account));
            pstmt.setInt(3, getCurrectRecordId(account));
            pstmt.executeUpdate();*/

            pstmt = conn.prepareStatement(sql2);
            pstmt.setInt(1, maxScore);
            pstmt.setInt(2, getUserIdbyAccount(account));
            pstmt.executeUpdate();
        }catch (Exception e){
            e.printStackTrace();
        }finally {
            if(pstmt!=null){
                try {
                    pstmt.close();
                }catch (Exception e){
                    e.printStackTrace();
                }
            }

        }
    }

    /**
    * @Author Ahtac
    * @Description 获取当前分数
    * @Date 05:58
    * @Param [account]
    * @return int
    **/
    public int getCurrectRecordId(String account) {
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        String sql = "select MAX(record_id) AS currect_record_id from game_record  where user_id = ?";
        try{
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1,getUserIdbyAccount(account));
            rs=pstmt.executeQuery();
            if(rs.next()){
//                System.out.println(rs.getInt("currect_record_id"));
                return rs.getInt("currect_record_id");

            }
        } catch (SQLException e) {
            e.printStackTrace();
        }finally {
            if(rs!=null){
                try {
                    rs.close();
                }catch (Exception e){
                    e.printStackTrace();
                }

            }
            if(pstmt!=null){
                try {
                    pstmt.close();
                }catch (Exception e){
                    e.printStackTrace();
                }
            }
        }
        return -1;
    }

    /**
    * @Author Ahtac
    * @Description 保存当前网格到数据库 普通模式
    * @Date 05:58
    * @Param [account, grid]
    * @return void
    **/
    public void saveGridToDb(String account, int[][] grid) {
        PreparedStatement pstmt = null;
        String sql = "update game_record set grid_state = ?,is_over= ?  where user_id = ? and record_id = ?";
        try{
            pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, ArraysAndJson.ArraysToJson(grid));
            pstmt.setString(2, "false");
            pstmt.setInt(3, getUserIdbyAccount(account));
            pstmt.setInt(4, getCurrectRecordId(account));
            pstmt.executeUpdate();
        }catch (Exception e){
            e.printStackTrace();
        }finally {
            if(pstmt!=null){
                try {
                    pstmt.close();
                }catch (Exception e){
                    e.printStackTrace();
                }
            }
        }
    }

    /**
    * @Author Ahtac
    * @Description 保存当前网格到数据库 继续模式
    * @Date 05:59
    * @Param [account, grid, recordId]
    * @return void
    **/
    public void saveGridToDb(String account, int[][] grid,int recordId) {
        PreparedStatement pstmt = null;
        String sql = "update game_record set grid_state = ?,is_over= ?  where user_id = ? and record_id = ?";
        try{
            pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, ArraysAndJson.ArraysToJson(grid));
            pstmt.setString(2, "false");
            pstmt.setInt(3, getUserIdbyAccount(account));
            pstmt.setInt(4, recordId);
            pstmt.executeUpdate();
        }catch (Exception e){
            e.printStackTrace();
        }finally {
            if(pstmt!=null){
                try {
                    pstmt.close();
                }catch (Exception e){
                    e.printStackTrace();
                }
            }
        }
    }

    /**
    * @Author Ahtac
    * @Description 从数据库获取网格 普通模式
    * @Date 06:00
    * @Param [account, recordId]
    * @return int[][]
    **/
    public int[][] getGridFromDb(String account,int recordId) {

        PreparedStatement pstmt = null;
        ResultSet rs = null;
        String sql = "select grid_state from game_record where user_id = ? and record_id = ?";
        String str = "";
        try{
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, getUserIdbyAccount(account));
            pstmt.setInt(2, recordId);
            rs=pstmt.executeQuery();
            if(rs.next()){
                str = rs.getString("grid_state");
            }
        }catch (Exception e){
            e.printStackTrace();
        }finally {
            if(rs!=null){
                try {
                    rs.close();
                }catch (Exception e){
                    e.printStackTrace();
                }
            }
        }
        return ArraysAndJson.JsonToArray(str);
    }

    /**
    * @Author Ahtac
    * @Description 设置游戏结束（不保存）
    * @Date 06:00
    * @Param [account, recordId]
    * @return void
    **/
    public void setIsover(String account, int recordId) {
        PreparedStatement pstmt = null;
        String sql = "update game_record set is_over = ? where user_id = ? and record_id = ?";
        try{
            pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, "true");
            pstmt.setInt(2, getUserIdbyAccount(account));
            pstmt.setInt(3, recordId);
            pstmt.executeUpdate();
        }catch (Exception e){
            e.printStackTrace();
        }finally {
            if(pstmt!=null){
                try {
                    pstmt.close();
                }catch (Exception e){
                    e.printStackTrace();
                }
            }
        }
    }

    /**
    * @Author Ahtac
    * @Description 判断记录是否存在
    * @Date 06:01
    * @Param [account, recordId]
    * @return boolean
    **/
    public boolean isRecordExists(String account, int recordId) {
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        String sql = "select record_id from game_record where user_id = ? and record_id = ? and is_over = ?";
        try {
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, getUserIdbyAccount(account));
            pstmt.setInt(2, recordId);
            pstmt.setString(3, "false");
            rs=pstmt.executeQuery();
            if(rs.next()){
                return true;
            }

        }catch (Exception e){
            e.printStackTrace();
        }finally {
            if(pstmt!=null){
                try {
                    pstmt.close();
                }catch (Exception e){
                    e.printStackTrace();
                }
            }
            if(rs!=null){
                try{
                    rs.close();
                }catch (Exception e){
                    e.printStackTrace();
                }
            }
        }
        return false;

    }

    public String getCurrectGameMode(String account, int recordId) {
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        String sql = "select game_mode from game_record where user_id = ? and record_id = ?";
        try{
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, getUserIdbyAccount(account));
            pstmt.setInt(2, recordId);
            rs=pstmt.executeQuery();
            if(rs.next()){
                String gameMode = rs.getString("game_mode") ;
                return gameMode;
            }
        }catch (Exception e){
            e.printStackTrace();
        }finally {
            if(pstmt!=null){
                try {
                    pstmt.close();
                }catch (Exception e){
                    e.printStackTrace();
                }
            }
            if(rs!=null){
                try{
                    rs.close();
                }catch (Exception e){
                    e.printStackTrace();
                }
            }
        }
        return "限时模式";
    }

    /**
    * @Author Ahtac
    * @Description 获取当前玩家游戏记录
    * @Date 06:01
    * @Param [account]
    * @return java.util.ArrayList<java.util.ArrayList<java.lang.String>>
    **/
    public ArrayList <ArrayList <String>> getGameRecord(String account) {
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        ArrayList <ArrayList<String>> listOutSide = new ArrayList();

        String sql = "select record_id,score,game_time from game_record where user_id = ? and is_over = ? and game_mode = ?";
        try{
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, getUserIdbyAccount(account));
            pstmt.setString(2, "false");
            pstmt.setString(3, "普通模式");
            rs =  pstmt.executeQuery();
            while(rs.next()){
                ArrayList <String> listInSide = new ArrayList();
                listInSide.add(rs.getString("record_id"));
                listInSide.add(rs.getString("score"));
                listInSide.add(rs.getString("game_time"));
                listOutSide.add(listInSide);
            }
            return listOutSide;

        }catch (Exception e){
            e.printStackTrace();
        }
        return null;
    }

    /**
    * @Author Ahtac
    * @Description 设置游戏模式为限时模式
    * @Date 06:01
    * @Param [useId, recordId]
    * @return void
    **/
    public void setTimingMode(int useId, int recordId) {
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        String sql = "update game_record set game_mode = ? where user_id = ? and record_id = ?";
        try{
            pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, "计时模式");
            pstmt.setInt(2, useId);
            pstmt.setInt(3, recordId);
            pstmt.executeUpdate();
        }catch (Exception e){
            e.printStackTrace();
        }
    }

}
