package com.example.scheduler.user.controller;

import com.example.scheduler.date.dto.CreateDateRequest;
import com.example.scheduler.date.dto.CreateDateResponse;
import com.example.scheduler.date.dto.GetDateResponse;
import com.example.scheduler.date.dto.GetDatesResponse;
import com.example.scheduler.user.dto.CreateUserRequest;
import com.example.scheduler.user.dto.CreateUserResponse;
import com.example.scheduler.user.dto.GetUserResponse;
import com.example.scheduler.user.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @PostMapping("/users")
    public ResponseEntity<CreateUserResponse> createUser(
            @RequestBody CreateUserRequest request
    ) {
        return ResponseEntity.status(HttpStatus.CREATED).body(userService.save(request));
    }

    @GetMapping("/users")
    public ResponseEntity<List<GetUserResponse>> getUsers() {
        return ResponseEntity.status(HttpStatus.OK).body(userService.findAll());
    }

    @GetMapping("/users/{userId}")
    public ResponseEntity<GetUserResponse> getDate(
            @PathVariable Long userId
    ) {
        return ResponseEntity.status(HttpStatus.OK).body(userService.findOne(userId));
    }
}
