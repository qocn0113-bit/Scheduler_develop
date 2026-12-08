package com.example.scheduler.comment.entity;

import com.example.scheduler.BaseEntity;
import com.example.scheduler.date.entity.Date;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Getter
@Table(name = "comments")
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Comment extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String author;
    private String content;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "date_id", nullable = false)
    private Date date;

    public Comment(String author, String content, Date date) {
        this.author = author;
        this.content = content;
        this.date = date;
    }
}
