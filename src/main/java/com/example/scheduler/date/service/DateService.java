package com.example.scheduler.date.service;

import com.example.scheduler.date.dto.*;
import com.example.scheduler.date.entity.Date;
import com.example.scheduler.date.repository.DateRepository;
import com.example.scheduler.exception.DateNotFoundException;
import com.example.scheduler.exception.UserNotFoundException;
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
    public CreateDateResponse save(CreateDateRequest request) {
        User user = userRepository.findById(request.getUserId()).orElseThrow(
                () -> new UserNotFoundException("존재하지 않는 유저입니다.")
        );
        Date date = new Date(
                request.getAuthor(),
                request.getTitle(),
                request.getContent(),
                user
        );
        Date saved = dateRepository.save(date);
        return new CreateDateResponse(
                saved.getId(),
                saved.getAuthor(),
                saved.getTitle(),
                saved.getContent(),
                saved.getCreatedAt(),
                saved.getModifiedAt()
        );
    }

    @Transactional(readOnly = true)
    public List<GetDatesResponse> findUserAll(Long userId) {
        userRepository.findById(userId).orElseThrow(
                () -> new UserNotFoundException("존재하지 않는 유저입니다.")
        );
        List<Date> dates = dateRepository.findAllByUserIdOrderByModifiedAtDesc(userId);
        List<GetDatesResponse> list = dates.stream()
                .map(date -> new GetDatesResponse(
                        date.getId(),
                        date.getAuthor(),
                        date.getTitle(),
                        date.getContent(),
                        date.getCreatedAt(),
                        date.getModifiedAt()
                )).toList();
        return list;
    }

    @Transactional(readOnly = true)
    public List<GetDatesResponse> findAll(String author) {
        if (author == null || author.isBlank()) {
            List<Date> dates = dateRepository.findAllByOrderByModifiedAtDesc();
            return dates.stream()
                    .map(date -> new GetDatesResponse(
                            date.getId(),
                            date.getAuthor(),
                            date.getTitle(),
                            date.getContent(),
                            date.getCreatedAt(),
                            date.getModifiedAt()
                    )).toList();
        }
        List<Date> dates = dateRepository.findAllByAuthorOrderByModifiedAtDesc(author);
        List<GetDatesResponse> list = dates.stream()
                .map(date -> new GetDatesResponse(
                        date.getId(),
                        date.getAuthor(),
                        date.getTitle(),
                        date.getContent(),
                        date.getCreatedAt(),
                        date.getModifiedAt()
                )).toList();
        return list;
    }

    @Transactional(readOnly = true)
    public GetDateResponse findOne(Long dateId) {
        Date date = dateRepository.findById(dateId).orElseThrow(
                () -> new DateNotFoundException("존재하지 않는 일정입니다.")
        );
        return new GetDateResponse(
                date.getId(),
                date.getAuthor(),
                date.getTitle(),
                date.getContent(),
                date.getCreatedAt(),
                date.getModifiedAt()
        );
    }

    @Transactional
    public UpdateDateResponse update(Long dateId, UpdateDateRequest request) {
        Date date = dateRepository.findById(dateId).orElseThrow(
                () -> new DateNotFoundException("존재하지 않는 일정입니다.")
        );

        if (request.getAuthor() != null && !request.getAuthor().isBlank()) {
            date.updateAuthor(request.getAuthor());
        }
        if (request.getTitle() != null && !request.getTitle().isBlank()) {
            date.updateTitle(request.getTitle());
        }

        return new UpdateDateResponse(
                date.getId(),
                date.getAuthor(),
                date.getTitle()
        );
    }

    @Transactional
    public void delete(Long dateId) {
        boolean existence = dateRepository.existsById(dateId);
        if (!existence) {
            throw new DateNotFoundException("존재하지 않는 일정입니다.");
        }
        dateRepository.deleteById(dateId);
    }

}
