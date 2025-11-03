package com.korit.study.ch22;

class Parent{
    int x,y;
    Parent(int x, int y){
        this.x = x;
        this.y = y;
    }
    int getArea(){
        return x*y;
    }
}
class Child extends Parent{
    int x;
    Child (int x){
        super(x,x);
    }
    int getArea(int x){
        return x;
    }
}

public class test11 {
    public static void main(String[] args) {
        Parent one = new Child(10);
        System.out.println(one.getArea());
        Child two = new Child(10);
        System.out.println(two.getArea(10));
    }
}
