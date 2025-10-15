package com.korit.study.ch06;

public class 연습문제2 {
    public static void main(String[] args) {
        int num1 = add(1,2);
        int num2 = add(2.5,3.5);
        int num3 = add(1,2,3);
        System.out.println(num1);
        System.out.println(num2);
        System.out.println(num3);

        printInfo("홍길동");
        printInfo("홍길동",20);
        printInfo("홍길동",20,"경북대");
    }

    // 2-1 덧셈 함수 오버로딩
    static int add(int a, int b){
        return a + b;
    }

    // 실수 2개를 더하는 함수를 오버로딩으로 작성하세요
    static int add(double a, double b) {
        return (int)(a + b);
    }

    // 정수 3개를 더하는 함수를 오버로딩으로 작성하세요
    static int add(int a, int b, int c) {
        return a + b + c;
    }

    // 2-2 정보 출력 함수 오버로딩
    static void printInfo(String name) {
        System.out.println("이름: " + name);
    }

    static void printInfo(String name, int age){
//        System.out.println("이름: " + name);
        printInfo(name);
        System.out.println("나이: " + age);

    }

    static void printInfo(String name, int age, String school){
//        System.out.println("이름: " + name);
//        System.out.println("나이: " + age);
        printInfo(name, age);
        System.out.println("학교: " + school);
    }
    // 이름과 나이를 출력하는 함수를 오버로딩으로 작성하세요
    // 이름, 나이, 학교를 출력하는 함수도 오버로딩으로 작성하세요
}
