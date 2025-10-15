package com.korit.study.ch05;

public class 연습문제_응용 {
    public static void main(String[] args) {
        int[] nums = {1, 2, 3, 1, 2, 3, 1, 3, 3};
        int count1 = 0;
        int count2 = 0;
        int count3 = 0;

        for (int i = 0; i < nums.length; i++){
            if (nums[i]==1){
                count1 += 1;
            } else if (nums[i]==2){
                count2 += 1;
            } else if (nums[i]==3){
                count3 += 1;
            }
        }

        int[] arr1 = new int[count1]; // 1들만 모으기
        int[] arr2 = new int[count2]; // 2들만 모으기
        int[] arr3 = new int[count3]; // 3들만 모으기

        for (int i = 0; i < count1 ; i++){
            arr1[i] = 1;
        }
        for (int i = 0; i < count2 ; i++){
            arr2[i] = 2;
        }
        for (int i = 0; i < count3 ; i++){
            arr3[i] = 3;
        }

        System.out.print("arr1 = ");
        for (int i = 0; i < count1 ; i++){
            System.out.print(arr1[i]+" ");
        }
        System.out.println();
        System.out.print("arr2 = ");
        for (int i = 0; i < count2; i++){
            System.out.print(arr2[i]+" ");
        }
        System.out.println();
        System.out.print("arr3 = ");
        for (int i = 0; i < count3 ; i++){
            System.out.print(arr3[i]+" ");
        }
    }
}
