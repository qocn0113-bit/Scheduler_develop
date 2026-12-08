package com.example.scheduler.date.repository;

import com.example.scheduler.date.entity.Date;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface DateRepository extends JpaRepository<Date, Long> {
    List<Date> findAllByOrderByModifiedAtDesc();
    List<Date> findAllByAuthorOrderByModifiedAtDesc(String author);
    List<Date> findAllByUserIdOrderByModifiedAtDesc(Long userId);

    List<Date> userId(Long userId);
}
