package com.korit.study.ch23;

public class WrapperMain {
    public static void main(String[] args){
        int num = 10;
        Integer num2 = 10; // autoBoxing
//        Integer num3 = new Integer(10); -> Boxing
        int num4 = num2; // autoUnBoxing
        String numStr = num2.toString();
        String numStr2 = ""+num;
        String numStr3 = Integer.toString(num);

        System.out.println(num2);
        System.out.println(numStr);
        System.out.println(numStr3);
    }
}
