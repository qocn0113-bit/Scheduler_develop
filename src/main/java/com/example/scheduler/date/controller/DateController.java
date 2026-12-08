package com.example.scheduler.date.controller;

import com.example.scheduler.date.dto.*;
import com.example.scheduler.date.service.DateService;
import com.example.scheduler.user.dto.SessionUser;
import lombok.RequiredArgsConstructor;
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
            @RequestBody CreateDateRequest request
    ) {
        return ResponseEntity.status(HttpStatus.CREATED).body(dateService.save(request));
    }

    @GetMapping("/dates")
    public ResponseEntity<List<GetDatesResponse>> getDates(
            @SessionAttribute("loginUser") SessionUser sessionUser
            ) {
        return ResponseEntity.status(HttpStatus.OK).body(dateService.findAll(sessionUser));
    }

    @GetMapping("/users/{userId}/dates")
    public ResponseEntity<List<GetDatesResponse>> getUserDates(
            @PathVariable Long userId
    ) {
        return ResponseEntity.status(HttpStatus.OK).body(dateService.findUserAll(userId));
    }

    @GetMapping("/dates/{dateId}")
    public ResponseEntity<GetDateResponse> getDate(
            @PathVariable Long dateId
    ) {
        return ResponseEntity.status(HttpStatus.OK).body(dateService.findOne(dateId));
    }

    @PutMapping("/dates/{dateId}")
    public ResponseEntity<UpdateDateResponse> updateDate(
            @PathVariable Long dateId,
            @RequestBody UpdateDateRequest request
    ) {
        return ResponseEntity.status(HttpStatus.OK).body(dateService.update(dateId, request));
    }

    @DeleteMapping("/dates/{dateId}")
    public ResponseEntity<Void> updateDate(
            @PathVariable Long dateId
    ) {
        dateService.delete(dateId);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }

}
