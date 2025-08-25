package com.cykj.game2048.util;


import java.util.Random;
import java.util.Scanner;

/**
 * @className: Common
 * @author: ahatc
 * @date: 2025/7/29 09:20
 * @version: 1.0
 * @description: 工具文件
 */

public class Common {
    //网格大小
    public static final int gridSize = 4;
    //输入
    public static Scanner sc = new Scanner(System.in);
    //随机数
    public static Random rd = new Random();

    //public static final Set<String> VALID_DIRECTIONS = Set.of("w", "s", "a", "d", "q", "c");
    //最大栈数量
    public static final int maxStackElement = 3;

    //是否继续游戏状态
    public static boolean isContinueGame = false;

    //是否是计时模式
    public static boolean isTimingmode = false;

}
