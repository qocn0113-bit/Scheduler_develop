package com.example.scheduler.comment.dto;

import lombok.Getter;

@Getter
public class GetCommentResponse {

    private final Long id;
    private final String author;
    private final String content;

    public GetCommentResponse(Long id, String author, String content) {
        this.id = id;
        this.author = author;
        this.content = content;
    }
}
