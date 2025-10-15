package com.korit.study.ch12;

import java.util.Date;

public class BoardMain {
    public static void main(String[] args) {
        Date now = new Date();
        int nowHours = now.getHours();
        int nowMinutes = now.getMinutes();

        // Board 배열 - boards -> 게시글 2개
        Board[] boards = new Board[2];
        // Board - id(정수), title(정수), contents(문자열), writer(Writer), comments(Comment[])

        // Writer - id(정수), name(문자열)
        Writer[] writers = new Writer[3];
        writers[0] = new Writer(111,"김사람");
        writers[1] =  new Writer(222,"이사람");
        writers[2] =  new Writer(333,"박악플");

        // Comment - id(정수), contents(문자열), writer(Writer)
        Comment[][] comments = new Comment[2][];
        comments[0] = new Comment[2];
        comments[1] = new Comment[2];
        comments[0][0] = new Comment(100,"ㅋㅋㅋㅋㅋ",writers[1],nowHours,nowMinutes);
        comments[0][1] = new Comment(200,"이것도 드립이야?",writers[2],nowHours,nowMinutes);
        comments[1][0] = new Comment(300,"웨지...",writers[0],nowHours,nowMinutes);
        comments[1][1] = new Comment(200,"ㄵ",writers[2],nowHours,nowMinutes);
//        Comment[] comments1 = new Comment[]{comment1,comment2};
//        Comment[] comments2 = new Comment[]{comment3,comment4};

        Board board1 = new Board(1,"아재개그(1)","자동차가 놀라면? 카놀라유",writers[0],comments[0],nowHours,nowMinutes);
        Board board2 = new Board(2,"아재개그(2)","감자가 질문을 하면? 웨지감자",writers[1],comments[1],nowHours,nowMinutes);
        // 1. Board 배열 2개의 공간 생성
        // 2. Writer 3명 생성
        // 3. Comment 4개 생성
        // 4. Board 2개 생성 -> 게시글 작성자와 댓글 작성자는 원하는 작성자를 주입한다.

        BoardPrintService boardPrintService = new BoardPrintService();
        System.out.println("=============================");
        boardPrintService.printInfoAll(board1);
        System.out.println("=============================");
        boardPrintService.printInfoAll(board2);
        System.out.println("=============================");

    }
}
