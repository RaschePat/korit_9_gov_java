package com.korit.study.ch04;

import java.util.Scanner;

public class Controller06 {
    public static void main(String[] args) {
        // 중첩 반복
        for (int i = 0; i < 5; i++){
            System.out.println("i = " + i);
            for (int j = 0; j < i ; j++){
                System.out.println("j = "+j);
            }
        }

//        구구단
        for (int i = 0; i < 9; i++){
            for (int j = 0; j < 9 ; j++){
                System.out.print(j+1+" x "+(i+1)+" = "+(i+1)*(j+1)+"\t");
            }
            System.out.println();
        }

        Scanner scanner = new Scanner(System.in);
        int startDan = scanner.nextInt();
        int endDan = scanner.nextInt();
//        if (startDan > endDan){
//            System.out.println("Error : 시작 단이 끝 단보다 큽니다.");
//        } else {
//            for (int i = startDan; i < endDan+1; i++){
//                System.out.println(i+"단");
//                for (int j = 0; j < 9 ; j++){
//                    System.out.println(i + " x "+(j+1)+" = " + i*(j+1)+"\t");
//                }
//            }
//
//        }

//        if (startDan > endDan){
//            System.out.println("Error : 시작 단이 끝 단보다 큽니다.");
//        } else {
//            for (int i = 0; i < 10; i++){
//                for (int j = startDan; j < endDan+1 ; j++){
//                    if (i == 0){
//                        System.out.print(j +"단" + "\t\t\t");
//                    }else {
//                        System.out.print(j + " x " + i + " = " + j * i + "\t");
//                    }
//                }
//                System.out.println();
//            }
//
//        }

        // 역순
        if (startDan > endDan){
            System.out.println("Error : 시작 단이 끝 단보다 큽니다.");
        } else {
            for (int i = 0; i < 10; i++){
                for (int j = endDan; j > startDan-1 ; j--){
                    if (i == 0){
                        System.out.print(j +"단" + "\t\t\t");
                    }else {
                        System.out.print(j + " x " + (10-i) + " = " + j * (10-i) + "\t");
                    }
                }
                System.out.println();
            }

        }
        scanner.close();
    }
}
