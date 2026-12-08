package com.example.scheduler.date.service;

import com.example.scheduler.date.dto.*;
import com.example.scheduler.date.entity.Date;
import com.example.scheduler.date.repository.DateRepository;
import com.example.scheduler.exception.DateNotFoundException;
import com.example.scheduler.exception.PasswordErrorException;
import com.example.scheduler.exception.UserNotFoundException;
import com.example.scheduler.user.dto.SessionUser;
import com.example.scheduler.user.entity.User;
import com.example.scheduler.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class DateService {

    private final DateRepository dateRepository;
    private final UserRepository userRepository;

    @Transactional
    public CreateDateResponse save(SessionUser sessionUser, CreateDateRequest request) {
        User user = userRepository.findById(sessionUser.getId()).orElseThrow(
                () -> new UserNotFoundException("존재하지 않는 유저입니다.")
        );
        if (!sessionUser.getId().equals(request.getUserId())) {
            throw new UserNotFoundException("로그인 된 유저가 아닙니다.");
        }
        Date date = new Date(
                request.getTitle(),
                request.getContent(),
                user
        );
        Date saved = dateRepository.save(date);
        return new CreateDateResponse(
                saved.getId(),
                saved.getTitle(),
                saved.getContent(),
                saved.getCreatedAt(),
                saved.getModifiedAt()
        );
    }

    @Transactional(readOnly = true)
    public List<GetDatesResponse> findAll(SessionUser sessionUser) {
        Long userId = sessionUser.getId();
        List<Date> dates = dateRepository.findAllByUserIdOrderByModifiedAtDesc(userId);
        return dates.stream()
                .map(date -> new GetDatesResponse(
                        date.getId(),
                        date.getTitle(),
                        date.getContent(),
                        date.getCreatedAt(),
                        date.getModifiedAt()
                )).toList();
    }

    @Transactional(readOnly = true)
    public GetDateResponse findOne(SessionUser sessionUser, Long dateId) {
        Long userId = sessionUser.getId();
        Date date = dateRepository.findByIdAndUserId(dateId, userId).orElseThrow(
                () -> new DateNotFoundException("존재하지 않는 일정입니다.")
        );
        return new GetDateResponse(
                date.getId(),
                date.getUser().getName(),
                date.getTitle(),
                date.getContent(),
                date.getCreatedAt(),
                date.getModifiedAt()
        );
    }

    @Transactional
    public UpdateDateResponse update(
            SessionUser sessionUser,
            Long dateId,
            UpdateDateRequest request
    ) {
        Long userId = sessionUser.getId();
        Date date = dateRepository.findByIdAndUserId(dateId, userId).orElseThrow(
                () -> new DateNotFoundException("존재하지 않는 일정입니다.")
        );
        if (request.getTitle() != null && !request.getTitle().isBlank()) {
            date.updateTitle(request.getTitle());
        }
        if (request.getContent() != null && !request.getContent().isBlank()) {
            date.updateContent(request.getContent());
        }
        return new UpdateDateResponse(
                date.getId(),
                date.getTitle(),
                date.getContent(),
                date.getCreatedAt(),
                date.getModifiedAt()
        );
    }

    @Transactional
    public void delete(SessionUser sessionUser, Long dateId) {
        Long userId = sessionUser.getId();
        Date date = dateRepository.findByIdAndUserId(userId, dateId).orElseThrow(
                () -> new DateNotFoundException("존재하지 않는 일정입니다.")
        );

        dateRepository.delete(date);
    }

}
