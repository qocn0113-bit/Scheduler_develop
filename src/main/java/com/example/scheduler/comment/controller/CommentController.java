package com.example.scheduler.comment.controller;

import com.example.scheduler.comment.dto.CreateCommentRequest;
import com.example.scheduler.comment.dto.CreateCommentResponse;
import com.example.scheduler.comment.dto.GetCommentResponse;
import com.example.scheduler.comment.service.CommentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class CommentController {

    private final CommentService commentService;

    @PostMapping("/comments")
    public ResponseEntity<CreateCommentResponse> createComment(
            @RequestBody CreateCommentRequest request
    ) {
        return ResponseEntity.status(HttpStatus.CREATED).body(commentService.save(request));
    }

    @GetMapping("/dates/{dateId}/comments")
    public ResponseEntity<List<GetCommentResponse>> getComments(
            @PathVariable Long dateId
    ) {
        return ResponseEntity.status(HttpStatus.OK).body(commentService.getAll(dateId));
    }
}
