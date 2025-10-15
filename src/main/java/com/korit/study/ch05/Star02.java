package com.korit.study.ch05;

public class Star02 {
    public static void main(String[] args) {
        int num = 10;
        for (int i = 0; i < num; i++){
            System.out.println(i<(num/2)?(i*2)+1:((num-i-1)*2)+1);
        }
        for (int i = 0; i < num; i++){
            System.out.println(i<(num/2)?(num/2)-i:i-(num/2));
        }

        for(int   i = 0; i < 10; i++){
            System.out.println(10 - i);
        }
    }
}
