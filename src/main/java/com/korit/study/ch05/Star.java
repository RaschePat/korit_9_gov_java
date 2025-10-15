package com.korit.study.ch05;

public class Star {
    public static void main(String[] args) {
        for (int i = 0; i < 4; i++){
            for (int j = 0; j < i+1; j ++){
                System.out.print("*");
            }
            System.out.println();
        }

        for (int i = 0; i < 4; i++){
            for (int j = 0; j < 4-i; j ++){
                System.out.print("*");
            }
            System.out.println();
        }


        for (int i = 0; i < 4; i++){
            for (int j = 0; j < 4-i; j ++){
                System.out.print("*");
            }
            System.out.println();
        }

        for (int i = 0; i < 5; i++){
            for (int j = 0; j < 5-(i+1); j++){
                System.out.print(" ");
            }
            for (int j = 0; j < 2*i+1; j++){
                System.out.print("*");
            }
            System.out.println();
        }

        for (int i = 0; i < 5; i++){
            for (int j = 0; j < i+1; j++){
                System.out.print(" ");
            }
            for (int j = 0; j < 5 - 2*(i-1); j++){
                System.out.print("*");
            }
            System.out.println();
        }

        int n = 12;

        for (int i = 0; i < n ; i++){
            for (int j = 0; j < n-(i+2); j++){
                System.out.print("*");
            }
            if (i != 0 && i != n-1){
                System.out.print(" ");
            }
            for (int j = 0; j < i-1; j++){
                System.out.print("*");
            }
            System.out.println();
        }
        System.out.println();


        for (int i = 0; i < n; i++){
            for (int j = 1; j <2*i; j ++){
                System.out.print("*");
            }

            if (i != 0) {
                System.out.print(" ");
            }
            for (int j = 0; j < 4*(n-1) - 4*i+1; j++){
                System.out.print("*");
            }

            if (i != 0){
                System.out.print(" ");
            }
            for (int j = 1; j < 2*i; j ++){
                System.out.print("*");
            }

            System.out.println();
        }

        for (int i = 2; i < n+1; i++){
            for (int j = 0; j < 2*n - 2*i-1; j ++){
                System.out.print("*");
            }

            if (i != n) {
                System.out.print(" ");
            }
            for (int j = 0; j < 4*i-3; j++){
                System.out.print("*");
            }

            if (i != n){
                System.out.print(" ");
            }
            for (int j = 0; j <2*n - 2*i-1; j ++){
                System.out.print("*");
            }

            System.out.println();
        }
    }
}
