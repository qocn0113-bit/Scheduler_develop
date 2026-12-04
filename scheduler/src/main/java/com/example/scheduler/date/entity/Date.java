package com.example.scheduler.date.entity;

import com.example.scheduler.BaseEntity;
import com.example.scheduler.user.entity.User;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@Entity
@Table(name = "dates")
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Date extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String author;
    private String title;
    private String content;

    /*@ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "user id", nullable = false)
    private User user;*/

    public Date(String author, String title, String content) {
        this.author = author;
        this.title = title;
        this.content = content;
    }

    public void updateAuthor(String author) {
        this.author = author;
    }

    public void updateTitle(String title) {
        this.title = title;
    }


}
