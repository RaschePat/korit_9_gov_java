package com.korit.study.ch10;

public class ClassAMain {
    public static void main(String[] args) {
        ClassA a = new ClassA();
        a.name = "김준일";
        a.age = 32;

        ClassB b = new ClassB("김준이",33);
        System.out.println(b.name);

        ClassC c = new ClassC("김준삼",24,"서면1번가");
        System.out.println(c.address);

        ClassD d = new ClassD("김준일",24,"서면1번가");
        System.out.println(d.name);
        System.out.println(d.age);
        System.out.println(d.address);

    }
}
