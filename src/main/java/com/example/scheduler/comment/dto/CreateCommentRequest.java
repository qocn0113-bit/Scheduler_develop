package com.example.scheduler.comment.dto;

import lombok.Getter;

@Getter
public class CreateCommentRequest {

    private Long dateId;
    private String author;
    private String content;
}
