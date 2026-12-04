package com.example.scheduler.date.dto;

import lombok.Getter;

@Getter
public class UpdateDateResponse {

    private final Long id;
    private final String author;
    private final String title;

    public UpdateDateResponse(Long id, String author, String title) {
        this.id = id;
        this.author = author;
        this.title = title;
    }
}
