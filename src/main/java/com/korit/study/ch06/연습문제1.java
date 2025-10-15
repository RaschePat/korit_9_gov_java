package com.korit.study.ch06;

import java.util.Date;

public class 연습문제1 {
    public static void main(String[] args) {
        hello();
        welcome("민석");
        int sq = square(4);
        System.out.println(sq);
        String isTime = isNowTime(11,40);
        System.out.println(isTime);
    }

    // 1-1 인사 함수
    static void hello(){
        System.out.println("안녕하세요!");
    }

    // 1-2 이름 인사 함수
    static void welcome(String name){
        System.out.printf("안녕하세요, [%s]님!\n",name);
    }

    // 1-3 숫자 제곱 함수
    static int square(int number){
        return (number*number);
    }

    // 1-4 현재 시간 함수
    static String nowTime(){
        return "현재 시간입니다.";
    }

    static String isNowTime(int hours, int minutes){
        Date now = new Date();
        int nowHours = now.getHours();
        int nowMinutes = now.getMinutes();
        return hours == nowHours && minutes == nowMinutes ? "현재 시간입니다." : "현재 시간이 아닙니다.";
    }


}
