package com.korit.study.ch25;

import com.korit.study.ch24.mapclass.BoardMap;
import com.korit.study.ch24.mapclass.CommentsMap;
import com.korit.study.ch24.mapclass.WriterMap;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

// 불변 컬렉션
public class ImmutableCollection {
    public static void main(String[] args) {
        List<String> iList = List.of("김준일","김준이");
        System.out.println(iList.get(0));
        Map<String, List<String>> iMap = Map.of(
                "k1",List.of("김준일","김준이"),
                "k2",List.of("김준삼","김준사"),
                "k3",List.of("김준오","김준육"),
                "k4",List.of("김준칠","김준팔","김준구")
        );

        List<BoardMap> boardMaps = new ArrayList<>();
        boardMaps.add(new BoardMap("제목 1","내용 1",
                List.of(
                new CommentsMap("김준이","댓글1"),
                new CommentsMap("김준이","댓글1")
                ),new WriterMap("김준일",32)));
        System.out.println(boardMaps);
    }
}
