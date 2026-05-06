package com.food.moodtracker.service.impl;

import com.food.moodtracker.dto.MoodRequest;
import com.food.moodtracker.dto.MoodResponse;
import com.food.moodtracker.dto.SummaryResponse;
import com.food.moodtracker.entity.Mood;
import com.food.moodtracker.exceptions.MultipleSubmissionsException;
import com.food.moodtracker.mapper.MoodMapper;
import com.food.moodtracker.repository.MoodRepository;
import com.food.moodtracker.service.MoodService;
import com.food.moodtracker.service.RedisCacheService;
import com.food.moodtracker.strategy.PriceService;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@RequiredArgsConstructor
@Transactional
@Service
@Slf4j
public class MoodServiceImpl implements MoodService {

    private final MoodRepository moodRepository;
    private final MoodMapper moodMapper;
    private final PriceService priceService;
    private final RedisCacheService redisCacheService;

    @Override
    public Page<MoodResponse> findMoods(Pageable pageable) {
        Page<Mood> moods = moodRepository.findAll(pageable);
        return moodMapper.toResponseList(moods);
    }

    @Override
    public MoodResponse submitMood(MoodRequest moodRequest, String clientId, HttpServletResponse response) {


        if (clientId == null) {
            clientId = UUID.randomUUID().toString();
            Cookie cookie = new Cookie("CLIENT_ID", clientId);
            cookie.setPath("/");
            cookie.setHttpOnly(true);
            cookie.setMaxAge(60 * 60 * 24); // 1 day
            response.addCookie(cookie);
        }

        Mood mood = moodMapper.toEntity(moodRequest);
        mood.setSubmissionDate(LocalDate.now());
        mood.setUpdatedAt(LocalDateTime.now());

        try {
            Mood save = moodRepository.save(mood);
            redisCacheService.saveItem(clientId);
            return moodMapper.toResponse(save);
        } catch (DataIntegrityViolationException ex) {
            throw new MultipleSubmissionsException("Maximum allowed submissions per day is exceeded");
        }
    }

    @Override
    public SummaryResponse getMoodSummary(LocalDate fromDate, LocalDate toDate) {
//        double studentPrice = priceService.calculatePrice("STUDENT", 200);
        List<Mood> moods;
        if (fromDate != null && toDate != null) {
            moods = moodRepository.findBySubmissionDateBetween(fromDate, toDate);
        } else {
            moods = moodRepository.findAll();
        }
        double overallMood = getOverallMood(moods);
        String[] comments = getComments(moods);
        return new SummaryResponse(overallMood, comments);
    }

    private static String[] getComments(List<Mood> moods) {
        return moods.stream().map(Mood::getComment).toArray(String[]::new);
    }

    private static double getOverallMood(List<Mood> moods) {
        return moods.stream().mapToInt(m -> m.getMoodCategory().getScore()).average().orElse(0.0);
    }
}
