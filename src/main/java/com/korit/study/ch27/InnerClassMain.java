package com.korit.study.ch27;

public class InnerClassMain {
    public static void main(String[] args) {
        User user = new User("test1","1234");
        System.out.println(user);

//        User.UserPrinter userPrinter = new User.UserPrinter(user.toString());
        // 생성된 객체 안에서 호출해야함
        User.UserPrinter userPrinter = user.new UserPrinter(user.toString());
        userPrinter.print();

        // 클래스 정의 시 static 을 사용하면 생성하지 않아도 괜찮다.
        User.UserPrinter2 userPrinter2 = new User.UserPrinter2(user.toString());
        userPrinter2.print();

    }
}
