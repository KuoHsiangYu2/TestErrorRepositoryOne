/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.test.err;

import static java.lang.System.out;

import java.util.ArrayList;

/**
 *
 * @author hsiangyu_翔宇_寫的爛程式碼
 */
public class Err01_02 {

    public static void main(String[] args) {
        // ++++++++++.
        // TestError1-start
        // primeList.size() -> 258689
        // 程式 前半部份 part-01 執行共花費：1219955 豪秒
        // TestError1-end
        // 3628801 質因數分解 = 11^1 * 329891^1
        // 後半段 part-02 程式執行共花費：11 豪秒
        // TestError1-end
        
        // 爛 code 算法太差。.
        // BUILD SUCCESSFUL (total time: 20 minutes 20 seconds)
        
        // ++++++++++.
        // 程式執行共花費：15640531 豪秒 .
        // 程式執行共花費：15640531 豪秒 .

        out.println("TestError1-start");
        long t1 = 0L;
        long t2 = 0L;
        t1 = System.currentTimeMillis();

        /**
         * input
         */
        // 拿這個數字來測試 .
        int input = 3628801;

        int inputBack = input;
        String ans = "";
        ArrayList<Integer> primeList = new ArrayList<Integer>();
        int divisor = 0;
        for (int i = 1; i <= input; i++) {
            divisor = 0;
            for (int j = 1; j <= i; j++) {
                if (i % j == 0) {
                    divisor++;
                    if (divisor == 3) {
                        // 這邊額外優化算法。確定不是質數就跳出，不用再算後續 因數 了。 .
                        break;
                    }
                }
            }
            if (2 == divisor) {
                primeList.add(i);
            }
        }
        out.println("primeList.size() -> " + primeList.size());
        t2 = System.currentTimeMillis();
        // 程式 前半部份 part-01 執行共花費： .
        out.print("The first part of the program (part-01) took a total time : ");
        out.print(t2 - t1);
        out.println(" millisecond");
        out.println("TestError1-end");

        long t3 = 0L;
        long t4 = 0L;
        t3 = System.currentTimeMillis();

        int[] primePow = new int[primeList.size()];
        int index = 0;
        while (true) {
            if ((input % primeList.get(index)) == 0) {
                input = input / primeList.get(index);
                primePow[index]++;
                if (1 == input) {
                    index++;
                    break;
                }
            } else {
                index++;
            }
        }
        for (int i = 0; i < index; i++) {
            if (primePow[i] > 0) {
                ans = ans + primeList.get(i) + "^" + primePow[i] + " * ";
            }
        }
        if (ans != null && ans.length() > 0) {
            ans = ans.substring(0, ans.length() - 3);
        }
        out.print(inputBack + " Prime Factorization = ");
        out.println(ans);
        t4 = System.currentTimeMillis();
        // 後半段 part-02 程式執行共花費： .
        out.print("Total execution time for the second part (part-02) : ");
        out.print(t4 - t3);
        out.println(" millisecond");
        out.println("TestError1-end");
    }
}
