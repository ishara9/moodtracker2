package com.food.moodtracker.service;

import com.food.moodtracker.dto.MoodRequest;
import com.food.moodtracker.dto.MoodResponse;
import com.food.moodtracker.dto.SummaryResponse;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.time.LocalDate;

public interface MoodService {

    Page<MoodResponse> findMoods(Pageable pageable);

    MoodResponse submitMood(MoodRequest moodRequest, String clientId, HttpServletResponse response);

    SummaryResponse getMoodSummary(LocalDate fromDate, LocalDate toDate);
}
