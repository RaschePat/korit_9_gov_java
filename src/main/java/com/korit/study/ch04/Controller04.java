package com.korit.study.ch04;

import com.korit.study.ch01.Print01;
import com.korit.study.ch01.Print02;

public class Controller04 {
    public static void main(String[] args) {

//        int i = 0;
//        while (i < 5){
//            i++;
//        }

        for (int i = 4; i < 100; i+=4){
            System.out.print(i+" ");
        }
        System.out.println(" ");

        for (int i = 0; i < 20; i++){
            int n = i + 1;
            String str = n % 2 == 0 ?" = 짝": " = 홀";
            System.out.print(n+str+" / ");


            if (n % 2 == 0){
                System.out.println(n + " = 짝");
                continue;
            }
            System.out.println(n + " = 홀");

        }


    }
}
