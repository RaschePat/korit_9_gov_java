package com.korit.study.ch24.mapclass;

public class WriterMap {
    private String name;
    private int age;


    public WriterMap(){
    }

    public WriterMap(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    @Override
    public String toString() {
        return "{\n" +
                "\t\t\t\"name\":\" " + name + '\"'+','+'\n' +
                "\t\t\t\"age\": " + age +'\n'+
                "\t\t}";
    }
}
