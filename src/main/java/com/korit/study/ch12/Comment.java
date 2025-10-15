package com.korit.study.ch12;

public class Comment {
    int id;
    String contents;
    Writer writer;
    int nowHour;
    int nowMinute;

    Comment(int id, String contents,Writer writer,int nowHour,int nowMinute){
        this.id = id;
        this.contents = contents;
        this.writer = writer;
        this.nowHour = nowHour;
        this.nowMinute = nowMinute;
    }
}
