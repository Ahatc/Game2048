package com.cykj.game2048.util;

import com.google.gson.Gson;

/**
 * @className: ArraysAndJson
 * @author: ahatc
 * @date: 2025/7/31 00:03
 * @version: 1.0
 * @description: 数据转换
 */

public class ArraysAndJson {
    private static Gson gson = new Gson();

    /**
    * @Author Ahtac
    * @Description 将数组网格转换为json格式
    * @Date 06:02
    * @Param [arrays]
    * @return java.lang.String
    **/
    public static String ArraysToJson(int[][] arrays) {
        if(arrays == null) return "[]";
        return  gson.toJson(arrays);
    }

    /**
    * @Author Ahtac
    * @Description 将json模式转换为数组网格
    * @Date 06:03
    * @Param [json]
    * @return int[][]
    **/
    public static int[][] JsonToArray(String json) {
        if(json == null) return new int[0][0];
        return  gson.fromJson(json, int[][].class);
    }
}
