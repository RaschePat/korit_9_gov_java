package com.korit.study.ch12;

public class BoardPrintService {
    void printInfoAll(Board board){
        System.out.print(board.id+". ");
        System.out.println(board.title);
        printInfoWriter(board.writer);
        System.out.println(board.nowHour+":"+ board.nowMinute);
        System.out.println();
        System.out.println(board.contents);
        System.out.println();
        printInfoComments(board.comments);
    }

    void printInfoComments(Comment[] comments){
        System.out.println("[댓글]");
        for (Comment comment : comments){
            printInfoComment(comment);
        }
    }

    void printInfoComment(Comment comment){
        System.out.println(comment.writer.name+"("+comment.id+") | "+comment.contents);
    }

    void printInfoWriter(Writer writer){
        System.out.print("[작성] ");
        System.out.print(writer.name+"("+ writer.id+")");
        System.out.print(" | ");
    }
}
