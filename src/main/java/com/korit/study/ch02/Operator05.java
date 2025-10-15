package com.korit.study.ch02;

public class Operator05 {
    public static void main(String[] args) {
        String r = 10 > 0 ? "0보다 커":"0보다 작아";
        double r2 = 10 > 0 ? 1.1 : 2.2;
        char r3 = 10 > 0 ? 'o' : 'x';
        System.out.println(r);
        System.out.println(r2);
        System.out.println(r3);
        String r4 = -10 > 0 ? "0보다 커" : -10 > -20 ? "-20보다 커" : "작아";
        System.out.println(r4);
        String r5 = 2002 % 100 == 0 ? "100의 배수" : "100의 배수가 아님";
        System.out.println(r5);

        int year = 1999; // 2024년, 2000년 윤년
        // 윤년인지 확인하세요. (4의 배수이면서 100의 배수가 아니거나) 또는 400의 배수
        String result = (year % 4 == 0 && year % 100 != 0) || (year % 400 == 0) ? "윤년입니다." : "평년입니다.";
        System.out.println(result);

//      출금 예제
        int 현재잔액 = 150000;
        int 출금금액 = 120000;
        boolean 출금불가능 = 현재잔액 - (출금금액 + 1000) < 0;

        String 상태 = 출금불가능 ? "실패":"성공"; // 성공, 실패
        int 출금액 = 상태 == "성공" ? 출금금액 + 1000 : 0;
        int 거래후잔액 = 상태 == "성공" ? 현재잔액 - 출금액 : 현재잔액;

        System.out.println("거래 상태: " + 상태);
        System.out.println("출금액: "+ 출금액 + "원 (수수료 1000원 포함)");
        System.out.println("거래 후 잔액: "+ 거래후잔액 + "원");
    }
}
