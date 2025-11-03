package com.korit.study.ch20;

import com.korit.study.ch01.Casting;

public class StaticMain {

    public static void main(String[] args) {
        StaticStudy staticStudy = new StaticStudy();
//        new StaticStudy().print("이차");
        staticStudy.print("김민석");
        StaticStudy.print("김인석");
        staticStudy.age = 10;
        System.out.println(staticStudy.age);
        System.out.println(StaticStudy.age2);
        StaticStudy.age2 = 20;
        System.out.println(StaticStudy.age2);
        staticStudy.age2 = 30;
        System.out.println(StaticStudy.age2);
        StaticStudy s2 = new StaticStudy();
        s2.age2 = 50;
        System.out.println(staticStudy.age2);
    }
}
