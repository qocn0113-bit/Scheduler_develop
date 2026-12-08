package com.example.scheduler.comment.service;

import com.example.scheduler.comment.dto.CreateCommentRequest;
import com.example.scheduler.comment.dto.CreateCommentResponse;
import com.example.scheduler.comment.dto.GetCommentResponse;
import com.example.scheduler.comment.entity.Comment;
import com.example.scheduler.comment.repository.CommentRepository;
import com.example.scheduler.date.entity.Date;
import com.example.scheduler.date.repository.DateRepository;
import com.example.scheduler.exception.DateNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CommentService {

    private final CommentRepository commentRepository;
    private final DateRepository dateRepository;

    @Transactional
    public CreateCommentResponse save(CreateCommentRequest request) {
        Date date = dateRepository.findById(request.getDateId()).orElseThrow(
                () -> new DateNotFoundException("존재하지 않는 일정입니다.")
        );
        Comment comment = new Comment(
                request.getAuthor(),
                request.getContent(),
                date
        );
        commentRepository.save(comment);
        return new CreateCommentResponse(
                comment.getId(),
                comment.getAuthor(),
                comment.getContent(),
                comment.getCreatedAt(),
                comment.getModifiedAt());
    }

    @Transactional
    public List<GetCommentResponse> getAll(Long dateId) {
        dateRepository.findById(dateId).orElseThrow(
                () -> new DateNotFoundException("존재하지 않는 일정입니다.")
        );
        List<Comment> comments = commentRepository.findAllByDateIdOrderByModifiedAtDesc(dateId);
        return comments.stream()
                .map(comment -> new GetCommentResponse(
                        comment.getId(),
                        comment.getAuthor(),
                        comment.getContent(),
                        comment.getCreatedAt(),
                        comment.getModifiedAt()
                )).toList();
    }
}
