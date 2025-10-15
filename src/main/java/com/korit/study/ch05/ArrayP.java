package com.korit.study.ch05;

import java.util.Arrays;
import java.util.Scanner;

public class ArrayP {
    public static void main(String[] args) {
        int[] arr = {1,2,3,4,5};
        int[] arr2 = arr;
        System.out.println(Arrays.toString(arr));
        System.out.println(Arrays.toString(arr2));

        int[] numbers = {1,2,3,4,5};
        int answer = 0;
        int maxNum = 0;
        int multi = 0;
        for (int i = 0; i < numbers.length-1  ; i++){
            for (int j = i+1; j < numbers.length; j++){
                multi = numbers[i]*numbers[j];
                maxNum = maxNum > multi ? maxNum : multi;
                System.out.println(maxNum);
            }
        }
        System.out.println(maxNum);

    }
}
