package com.example.scheduler.date.controller;

import com.example.scheduler.date.dto.*;
import com.example.scheduler.date.service.DateService;
import com.example.scheduler.user.dto.SessionUser;
import lombok.RequiredArgsConstructor;
import org.hibernate.Session;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class DateController {

    private final DateService dateService;

    @PostMapping("/dates")
    public ResponseEntity<CreateDateResponse> createDate(
            @SessionAttribute("loginUser") SessionUser sessionUser,
            @RequestBody CreateDateRequest request
    ) {
        return ResponseEntity.status(HttpStatus.CREATED).body(dateService.save(sessionUser, request));
    }

    @GetMapping("/dates")
    public ResponseEntity<List<GetDatesResponse>> getDates(
            @SessionAttribute("loginUser") SessionUser sessionUser
    ) {
        return ResponseEntity.status(HttpStatus.OK).body(dateService.findAll(sessionUser));
    }

    @GetMapping("/dates/{dateId}")
    public ResponseEntity<GetDateResponse> getDate(
            @SessionAttribute("loginUser") SessionUser sessionUser,
            @PathVariable Long dateId
            ) {
        return ResponseEntity.status(HttpStatus.OK).body(dateService.findOne(sessionUser, dateId));
    }

    @PutMapping("/dates/{dateId}")
    public ResponseEntity<UpdateDateResponse> updateDate(
            @SessionAttribute("loginUser") SessionUser sessionUser,
            @PathVariable Long dateId,
            @RequestBody UpdateDateRequest request
    ) {
        return ResponseEntity.status(HttpStatus.OK).body(dateService.update(sessionUser, dateId, request));
    }

    @DeleteMapping("/dates/{dateId}")
    public ResponseEntity<Void> updateDate(
            @SessionAttribute("loginUser") SessionUser sessionUser,
            @PathVariable Long dateId
    ) {
        dateService.delete(sessionUser, dateId);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }

}
