package com.example.scheduler.date.repository;

import com.example.scheduler.date.entity.Date;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface DateRepository extends JpaRepository<Date, Long> {
    List<Date> findAllByOrderByModifiedAtDesc();
    List<Date> findAllByUserIdOrderByModifiedAtDesc(Long userId);
    Optional<Date> findByIdAndUserId(Long dateId, Long userId);
}
