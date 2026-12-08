package com.example.scheduler.date.dto;

import jakarta.validation.constraints.Size;
import lombok.Getter;

@Getter
public class CreateDateRequest {

    private Long userId;
    @Size(max = 10, message = "글자수를 초과했습니다.")
    private String author;
    @Size(max = 4, message = "글자수를 초과했습니다.")
    private String title;
    private String content;

}
