package com.korit.study.ch24.mapclass;

import java.util.List;

public class BoardMap {
    private String title;
    private WriterMap writerMap;
    private String content;
    private List<CommentsMap> commentsMaps;

    public BoardMap(){
    }

    public BoardMap(String title, String content, List<CommentsMap> commentsMaps, WriterMap writerMap) {
        this.title = title;
        this.writerMap = writerMap;
        this.content = content;
        this.commentsMaps = commentsMaps;
    }

    public String getTitle() {
        return title;
    }

    public String getContent() {
        return content;
    }

    public List<CommentsMap> getCommentsMaps() {
        return commentsMaps;
    }

    public WriterMap getWriterMap() {
        return writerMap;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setWriterMap(WriterMap writerMap) {
        this.writerMap = writerMap;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public void setCommentsMaps(List<CommentsMap> commentsMaps) {
        this.commentsMaps = commentsMaps;
    }

    @Override
    public String toString() {
        return "\n\t{\n" +
                "\t\t\"title\":\"" + title + '\"'+','+'\n' +
                "\t\t\"writer\":" + writerMap +','+'\n'+
                "\t\t\"content\":\"" + content + '\"'+','+'\n' +
                "\t\t\"comments\":"  + commentsMaps + "\n" +
                "\t}\n";
    }
}
