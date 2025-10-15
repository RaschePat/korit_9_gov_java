package com.korit.study.ch13;

public class 클라이언트에서받은객체 {
    String username;
    String password;
    String fullName;
    String email;


    데이터베이스에보낼객체 to() {
        데이터베이스에보낼객체 a = new 데이터베이스에보낼객체(); // ()에 빨간줄이 생기는 이유는 이미 존재하기 때문 - 오버로딩으로 해결
        a.username = username;
        a.password = password;
        a.name = fullName;
        a.email= email;
        return a;
    }

    데이터베이스에보낼객체 to2() {
        return new 데이터베이스에보낼객체(username,password,fullName,email);
    }
}
