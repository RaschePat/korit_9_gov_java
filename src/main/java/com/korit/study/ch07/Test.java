package com.korit.study.ch07;

public class Test {
    public static void main(String[] args) {
        int n = 1234;
        int ln = 0;
        int sumNum = 0;
        for (int i = 0; i < 8; i++){
            while (n != 0){
                ln = n % 10;
                n = n / 10;
                System.out.println(ln);
                sumNum += ln;
                break;
            }
        }
        System.out.println(sumNum);

    }
}
