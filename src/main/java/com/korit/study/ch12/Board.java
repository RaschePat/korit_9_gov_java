package com.korit.study.ch12;

public class Board {
    int id;
    String title;
    String contents;
    Writer writer;
    Comment[] comments;
    int nowHour;
    int nowMinute;

    Board(int id, String title, String contents, Writer writer,Comment[] comments,int nowHour,int nowMinute){
        this.id = id;
        this.title = title;
        this.contents = contents;
        this.writer = writer;
        this.comments = comments;
        this.nowHour = nowHour;
        this.nowMinute = nowMinute;
    }
}
