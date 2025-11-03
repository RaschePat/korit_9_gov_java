package com.korit.study.ch24.mapclass;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class BoardMapMain {
    public static void main(String[] args) {

//        WriterMap writer1= new WriterMap("김준일",32);
//        WriterMap writer2 = new WriterMap("김준사",34);
//        CommentsMap comments1 = new CommentsMap("김준이","댓글 내용1");
//        CommentsMap comments2 = new CommentsMap("김준삼","댓글 내용2");
//        List<CommentsMap> commentsMaps1 = new ArrayList<>();
//        commentsMaps1.add(comments1);
//        commentsMaps1.add(comments2);
//
//        CommentsMap comments3 = new CommentsMap("김준오","댓글 내용11");
//        CommentsMap comments4 = new CommentsMap("김준육","댓글 내용22");
//        List<CommentsMap> commentsMaps2 = new ArrayList<>();
//        commentsMaps2.add(comments3);
//        commentsMaps2.add(comments4);
//
//        BoardMap boardMap1 = new BoardMap("게시판 제목1","게시판 내용1",commentsMaps1, writer1);
//        BoardMap boardMap2 = new BoardMap("게시판 제목2","게시판 내용2",commentsMaps2, writer2);

//        List<BoardMap> boardContent= new ArrayList<>();
//        boardContent.add(boardMap1);
//        boardContent.add(boardMap2);

        // 강사님 풀이
        List<BoardMap> boardContent= new ArrayList<>();
        boardContent.add(new BoardMap());
        boardContent.get(0).setTitle("게시판 제목1");
        boardContent.get(0).setWriterMap(new WriterMap("김준일",32));
        boardContent.get(0).setContent("게시판 내용1");
        boardContent.get(0).setCommentsMaps(new ArrayList<>());
        boardContent.get(0).getCommentsMaps().add(new CommentsMap("김준이","댓글 내용1"));
        boardContent.get(0).getCommentsMaps().add(new CommentsMap("김준삼","댓글 내용2"));

        BoardMap boardMap = new BoardMap();
        boardMap.setTitle("게시판 제목2");
        boardMap.setWriterMap(new WriterMap("김준사",34));
        boardMap.setContent("게시판 내용2");
        List<CommentsMap> commentsMaps = new ArrayList<>();
        commentsMaps.add(new CommentsMap("김준오","댓글 내용11"));
        commentsMaps.add(new CommentsMap("김준육","댓글 내용22"));
        boardMap.setCommentsMaps(commentsMaps);
        boardContent.add(boardMap);

        /// /////////////////////////////////////////
        List<CommentsMap> commentsMaps2 = new ArrayList<>();
        commentsMaps2.add(new CommentsMap("김준오","댓글 내용11"));
        commentsMaps2.add(new CommentsMap("김준육","댓글 내용22"));

        BoardMap boardMap2 = new BoardMap("게시판 제목2",
                "게시판 내용2",
                commentsMaps2,
                new WriterMap("김준사",34));

        System.out.println(boardContent);


    }
}
