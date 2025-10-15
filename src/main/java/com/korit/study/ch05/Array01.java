package com.korit.study.ch05;

public class Array01 {
    public static void main(String[] args) {
        int n1 = 1;
        int n2 = 2;
        int n3 = 3;

        int[] nums = {1,2,3}; // 앞에 자료형이 명시되어 있을 경우 생략 가능
        int[] nums2 = new int[] {1,2,3};
        int[] nums4 = new int[] {1,2,3,0,0}; //5개의 공간을 선언하고 싶을때

        int[] nums3 = new int[3];
        nums3[0] = 1;
        nums3[1] = 2;
        nums3[2] = 3;

//        System.out.println({ 1, 2, 3 }[0]); // 자료형이 없을 경우 생략 불가능
        System.out.println(new int[] { 1, 2, 3 }[0]);

        for (int i = 0; i < 3; i++){
            System.out.println(nums3[i]);
        }

        String[] names = {"김준일","김준이","김준삼"};
        for (int i = 0 ; i < 3 ; i ++){
            System.out.println("이름: "+names[i]);
        }

        // forEach
        for (int i : new int[] {1,2,3,4













        }) {
            System.out.println(i);
        }
    }
}
