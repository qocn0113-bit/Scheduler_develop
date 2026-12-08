package com.example.scheduler.user.service;

import com.example.scheduler.config.PasswordEncoder;
import com.example.scheduler.date.entity.Date;
import com.example.scheduler.exception.DateNotFoundException;
import com.example.scheduler.exception.DuplicateEmailException;
import com.example.scheduler.exception.PasswordErrorException;
import com.example.scheduler.exception.UserNotFoundException;
import com.example.scheduler.user.dto.*;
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
    private final PasswordEncoder passwordEncoder;

    @Transactional
    public SignupResponse signup(SignupRequest request) {
        boolean existence = userRepository.existsByEmail(request.getEmail());
        if (existence) {
            throw new DuplicateEmailException("이미 사용 중인 이메일입니다.");
        }
        String encodedPassword = passwordEncoder.encode(request.getPassword());
        User user = new User(
                request.getName(),
                request.getEmail(),
                encodedPassword
        );
        User saved = userRepository.save(user);
        return new SignupResponse(
                saved.getId(),
                saved.getName(),
                saved.getEmail()
        );
    }

    @Transactional
    public SessionUser login(LoginRequest request) {
        User user = userRepository.findByEmail(request.getEmail()).orElseThrow(
                () -> new UserNotFoundException("존재하지 않는 유저입니다.")
        );
        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new PasswordErrorException("비밀번호가 옳지 않습니다.");
        }
        return new SessionUser(
                user.getId(),
                user.getName(),
                user.getEmail()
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
                () -> new UserNotFoundException("존재하지 않는 유저입니다.")
        );
        return new GetUserResponse(
                user.getId(),
                user.getName(),
                user.getEmail()
        );
    }

    @Transactional
    public UpdateUserResponse update(Long userId, UpdateUserRequest request) {
        User user = userRepository.findById(userId).orElseThrow(
                () -> new UserNotFoundException("존재하지 않는 유저입니다.")
        );
        if (!request.getPassword().equals(user.getPassword())) {
            throw new PasswordErrorException("비밀번호가 옳지 않습니다.");
        }
        if (request.getName() != null && !request.getName().isBlank()) {
            user.updateName(request.getName());
        }
        if (request.getEmail() != null && !request.getEmail().isBlank()) {
            user.updateEmail(request.getEmail());
        }

        return new UpdateUserResponse(
                user.getId(),
                user.getName(),
                user.getEmail()
        );
    }

    @Transactional
    public void delete(SessionUser sessionUser, Long userId, DeleteUserRequest request) {
        Long sessionUserId = sessionUser.getId();
        User user = userRepository.findById(sessionUserId).orElseThrow(
                () -> new UserNotFoundException("찾을 수 없습니다.")
        );
        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new PasswordErrorException("비밀번호가 옳지 않습니다.");
        }
        userRepository.deleteById(userId);

    }

}
