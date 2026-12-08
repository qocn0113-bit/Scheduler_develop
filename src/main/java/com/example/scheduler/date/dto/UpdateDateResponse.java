package com.example.scheduler.date.dto;

import lombok.Getter;

@Getter
public class UpdateDateResponse {

    private final Long id;
    private final String title;
    private final String content;

    public UpdateDateResponse(Long id, String title, String content) {
        this.id = id;
        this.title = title;
        this.content = content;
    }
}
