package com.korit.study.ch21;

public class SingletonMain {
    public static void main(String[] args) {
        com.korit.study.ch21.ClassA a = new ClassA();
        com.korit.study.ch21.ClassB b = new ClassB();
        com.korit.study.ch21.ClassC c = new ClassC();
//        Singleton singleton = new Singleton("test");

        a.run();
        b.run();
        c.run();

    }
}
