package com.korit.study.ch05;

public class 연습문제2 {
    public static void main(String[] args) {
        // 1번
        int[] nums = {10,20,30,40,50};
        for (int i = 0; i<5; i++){
            System.out.println(nums[i]);
        }

        // 2번
        int[] nums2 = {5, 10, 15, 20, 25};
        int total = 0;
        for (int i = 0; i < 5; i++){
            total += nums2[i];
        }
        System.out.println("배열 요소들의 합: "+total);

        // 3번
        int[] nums3 = {23, 45, 12, 67, 34, 89, 11};
        int lNum = 0;
        for (int i = 0; i < nums3.length; i++){
            lNum = nums3[i] > lNum ? nums3[i] : lNum;
        }
        System.out.println("배열의 최댓값: "+lNum);

        // 4번
        int[] nums4 = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        System.out.print("짝수: ");
        for (int i = 0; i < nums4.length; i++){
            if (nums4[i]%2==0){
                System.out.print(nums4[i]+" ");
            }
        }
        System.out.println();

        // 배열에 추가
        int[] evens = new int[0];
        System.out.print("짝수:");

//        for (int i = 0; i < nums4.length; i++){
//            if (nums4[i] % 2 == 0){
//                evens = new int[evens.length+1]; // 조건에 맞는 i값은 1, 3 이렇게 증가함
//                evens[evens.length-1] = nums4[i];   // 따라서 배열의 길이를 기준으로 인덱스 번호를 만듦
//                System.out.print(" "+evens[evens.length-1]);
//            }

        for (int i = 0; i < nums4.length; i++){
            if (nums4[i] % 2 == 0){
                int[] temp = new int[evens.length+1]; // 임시 배열을 생성한다.
                for (int j = 0; j < evens.length; j++){
                    temp[j] = evens[j];
                }
                evens = temp;
                evens[evens.length-1] = nums4[i];
                System.out.print(" "+evens[evens.length-1]);
            }
        }
        System.out.println();

        // 반복 연습
        int[] numP = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        int[] evensP = new int[0];

        for (int i = 0; i < numP.length; i++){
            if (numP[i] % 2 == 0){
                int[] tempP = new int[evensP.length+1];
                for (int j = 0; j < evensP.length; j++){
                    tempP[j] = evensP[j];
                }
                evensP = tempP;
                evensP[evensP.length-1] = numP[i];
                System.out.print(" "+evensP[evensP.length-1]);
            }
        }

        // 5번
        int[] nums5 = {1, 2, 3, 4, 5};
        int l = nums5.length;
        for (int i = 0; i < l; i++){
            System.out.print(nums5[l-(i+1)]+" ");
        }

        System.out.println();

        // 6번
        int[] nums6 = {3, 7, 3, 9, 3, 1, 3, 5};
        int count = 0;
        for (int i = 0; i < nums6.length; i++){
            if (nums6[i]==3){
                count++;
            }
        }
        System.out.println("숫자 3의 개수: "+ count + "개");

        // 7번
        int[] nums7 = {80, 90, 75, 85, 95};
        int total7 = 0;
        for (int i = 0; i < nums7.length; i++){
            total7 += nums7[i];
        }
        double average7 = (double) total7/nums7.length;
        System.out.printf("배열의 평균: %.2f",average7);

        System.out.println();

        // 8번
        int[] arr1 = {1, 2, 3, 4, 5};
        int[] arr2 = {6, 7, 8, 9, 10};
        System.out.print("합 배열: ");
        for (int i=0; i < arr1.length; i++){
            System.out.print(arr1[i]+arr2[i]+" ");
        }
        System.out.println();

        // 9번
        int[] nums9 = {45, 23, 67, 12, 89, 34, 78};
        int maxNum = nums9[0];
        int minNum = nums9[0];

        for (int i = 0; i < nums9.length; i++){
            maxNum = nums9[i] > maxNum ? nums9[i] : maxNum;
            minNum = nums9[i] > minNum ? minNum : nums9[i];
        }
        System.out.print("최솟값: "+minNum);
        System.out.print("최댓값: "+maxNum);

        System.out.println();

        // 10번
        int[] nums10 = {85, 92, 78, 96, 88, 73, 99, 82};
        for (int i = 0; i < nums10.length; i++){
            String case10 = nums10[i] >= 90 ? "A" :
                                    nums10[i] >= 80 ? "B" :
                                            nums10[i] >= 70 ? "C" : "D";
            System.out.printf("학생 %d: %d점 - %s등급\n",i+1,nums10[i],case10);
        }
    }
}
