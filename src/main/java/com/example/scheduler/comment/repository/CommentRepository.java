package com.example.scheduler.comment.repository;

import com.example.scheduler.comment.entity.Comment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CommentRepository extends JpaRepository<Comment, Long> {
    List<Comment> findAllByDateIdOrderByModifiedAtDesc(Long dateId);
}
