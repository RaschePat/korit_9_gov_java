package com.korit.study.ch24;

import java.util.*;
public class BoardMain {
    public static void main(String[] args) {
        // 게시판
        // hash map과 list를 써서 이 구조 만들기
        // map {}, list[]


        Map<String, Object> writer1 = new LinkedHashMap<>();
        writer1.put("name","김준일");
        writer1.put("age",32);

        Map<String, Object> writer2 = new LinkedHashMap<>();
        writer2.put("name","김준사");
        writer2.put("age",34);

        Map<String, String> comment1 = new LinkedHashMap<>();
        comment1.put("writer","김준이");
        comment1.put("content","댓글 내용1");

        Map<String, String> comment2 = new LinkedHashMap<>();
        comment2.put("writer","김준삼");
        comment2.put("content","댓글 내용2");


        List<Map<String, String>> commentList1 = new ArrayList<>();
        commentList1.add(comment1);
        commentList1.add(comment2);

        Map<String, String> comment3 = new LinkedHashMap<>();
        comment3.put("writer","김준오");
        comment3.put("content","댓글 내용11");

        Map<String, String> comment4 = new LinkedHashMap<>();
        comment4.put("writer","김준육");
        comment4.put("content","댓글 내용22");


        List<Map<String, String>> commentList2 = new ArrayList<>();
        commentList2.add(comment3);
        commentList2.add(comment4);


        Map<String, Object> board1 = new LinkedHashMap<>();
        board1.put("title","게시판 제목1");
        board1.put("writer",writer1);
        board1.put("content","게시판 내용1");
        board1.put("comments",commentList1);

        Map<String, Object> board2 = new LinkedHashMap<>();
        board2.put("title","게시판 제목2");
        board2.put("writer",writer2);
        board2.put("content","게시판 내용2");
        board2.put("comments",commentList2);

        List<Map<String, Object>> boardList = new ArrayList<>();
        boardList.add(board1);
        boardList.add(board2);

        System.out.println(boardList);




        /**
         * [
         *      {
         *            "title": "게시판 제목1",
         *            "writer": {
         *                  "name": "김준일", // string + string
         *                  "age": 32, // string + Integer value => Object
 *                      },
         *
         *
         */
    }
}
