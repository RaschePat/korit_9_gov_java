package com.korit.study.ch05;

import java.sql.Array;
import java.util.Arrays;

public class 연습문제5 {
    public static void main(String[] args) {
        int[] nums = {1, 2, 3, 1, 2, 3, 1, 3, 3};
        int[] arr1 = new int[0]; // 1들만 모으기
        int[] arr2 = new int[0]; // 2들만 모으기
        int[] arr3 = new int[0]; // 3들만 모으기

        for (int i = 0; i < nums.length; i++){
            switch (nums[i]){
                case 1:
                    int[] temp = new int[arr1.length+1];
                    for (int j = 0; j < arr1.length ; j++){
                        temp[j] = arr1[j];
                    }
                    arr1 = temp;
                    arr1[arr1.length-1] = nums[i];
                    break;
                case 2:
                    int[] temp2 = new int[arr2.length+1];
                    for (int j = 0; j < arr2.length ; j++){
                        temp2[j] = arr2[j];
                    }
                    arr2 = temp2;
                    arr2[arr2.length-1] = nums[i];
                    break;
                case 3:
                    int[] temp3 = new int[arr3.length+1];
                    for (int j = 0; j < arr3.length ; j++){
                        temp3[j] = arr3[j];
                    }
                    arr3 = temp3;
                    arr3[arr3.length-1] = nums[i];
                    break;

            }
        }
        System.out.print("arr1 = ");
        for (int i = 0; i < arr1.length ; i++){
            System.out.print(arr1[i]+" ");
        }
        System.out.println();
        System.out.print("arr2 = ");
        for (int i = 0; i < arr2.length ; i++){
            System.out.print(arr2[i]+" ");
        }
        System.out.println();
        System.out.print("arr3 = ");
        for (int i = 0; i < arr3.length ; i++){
            System.out.print(arr3[i]+" ");
        }
    }
}
