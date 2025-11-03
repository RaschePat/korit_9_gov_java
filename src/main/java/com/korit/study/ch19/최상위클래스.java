package com.korit.study.ch19;

import com.korit.study.ch01.Type;

import java.util.Scanner;

public class 최상위클래스 {
    public static void main(String[] args) {
        int a = 10;
        double b = a;
        Object c = a;
        Object d = b;
        Object e = "test";
        String f = "abc";
        // Car 객체 생성 Car클래스는 object를 상속받고  있지 않음
        Car car = new Car("k3","화이트");
        Car car2 = new Car("k3","화이트");
        System.out.println(car.equals(car2));
        Object g = car;
        String h = car.toString();

        System.out.println(h);
        System.out.println(car);

        String name1 = "김준일";
        String name2 = "김준일";
        boolean result1 = name1 == name2;
        System.out.println(result1);
        String name3  = new String("김준일");
        System.out.println(name3+" 입니다.");
        Scanner scanner = new Scanner(System.in);
        String name4 = scanner.nextLine();
        System.out.println(name4);
        boolean result2 = name1 == name3;
        System.out.println(result2);
        boolean result3 = name2 == name4;
        System.out.println(result3);
    }
}
