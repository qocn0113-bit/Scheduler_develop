package com.example.scheduler.user.service;

import com.example.scheduler.date.dto.GetDatesResponse;
import com.example.scheduler.user.dto.CreateUserRequest;
import com.example.scheduler.user.dto.CreateUserResponse;
import com.example.scheduler.user.dto.GetUserResponse;
import com.example.scheduler.user.entity.User;
import com.example.scheduler.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    @Transactional
    public CreateUserResponse save(CreateUserRequest request) {
        User user = new User(
                request.getName(),
                request.getEmail()
        );
        User saved = userRepository.save(user);
        return new CreateUserResponse(
                saved.getId(),
                saved.getName(),
                saved.getEmail()
        );
    }

    @Transactional(readOnly = true)
    public List<GetUserResponse> findAll() {
        List<User> all = userRepository.findAll();
        return all.stream()
                .map(user -> new GetUserResponse(
                        user.getId(),
                        user.getName(),
                        user.getEmail())
                ).toList();
    }

    @Transactional(readOnly = true)
    public GetUserResponse findOne(Long userId) {
        User user = userRepository.findById(userId).orElseThrow(
                () -> new IllegalStateException("존재하지 않습니다.")
        );
        return new GetUserResponse(
                user.getId(),
                user.getName(),
                user.getEmail()
        );
    }
}
