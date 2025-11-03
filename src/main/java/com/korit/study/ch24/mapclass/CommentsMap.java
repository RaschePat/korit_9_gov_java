package com.korit.study.ch24.mapclass;

public class CommentsMap {
    private String writer;
    private String content;

    public CommentsMap(){
    }

    public CommentsMap(String writer, String content) {
        this.writer = writer;
        this.content = content;
    }

    public String getWriter() {
        return writer;
    }

    public String getContent() {
        return content;
    }

    @Override
    public String toString() {
        return "\n\t\t\t{" +
                "\n\t\t\t\t\"writer\": \"" + writer + '\"'+',' +
                "\n\t\t\t\t\"content\": \"" + content + '\"'+
                "\n\t\t\t}\n\t\t";
    }
}
