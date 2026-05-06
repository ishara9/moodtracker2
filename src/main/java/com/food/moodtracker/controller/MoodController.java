package com.food.moodtracker.controller;

import com.food.moodtracker.dto.MoodRequest;
import com.food.moodtracker.dto.MoodResponse;
import com.food.moodtracker.dto.SummaryResponse;
import com.food.moodtracker.exceptions.MultipleSubmissionsException;
import com.food.moodtracker.service.MoodService;
import com.food.moodtracker.service.RedisCacheService;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;

@RestController
@RequestMapping("/api/v1")
@RequiredArgsConstructor
public class MoodController {

    private final MoodService moodService;
    private final RedisCacheService redisCacheService;

    @PostMapping("/moods")
    public ResponseEntity<MoodResponse> submitMood(@RequestBody MoodRequest moodRequest,
                                                   @CookieValue(value = "CLIENT_ID", required = false) String clientId,
                                                   HttpServletResponse response) {

        if (redisCacheService.isItemExist(clientId)) {
            throw new MultipleSubmissionsException("Too many requests per Day as recorded in Redis TTL: "+ redisCacheService.getRemainingTtl(clientId));
        }

        MoodResponse mood = moodService.submitMood(moodRequest, clientId, response);
        return ResponseEntity.status(HttpStatus.CREATED).body(mood);
    }

    @GetMapping("/moods")
    public ResponseEntity<Page<MoodResponse>> findMoods(Pageable pageable) {
        Page<MoodResponse> moodResponses = moodService.findMoods(pageable);
        return ResponseEntity.status(HttpStatus.OK).body(moodResponses);
    }

    @GetMapping("/moods/summary")
    public ResponseEntity<SummaryResponse> getMoodSummary(@RequestParam(value = "fromDate", required = false) LocalDate fromDate,
                                                          @RequestParam(value = "toDate", required = false) LocalDate toDate) {
        SummaryResponse summaryResponse = moodService.getMoodSummary(fromDate, toDate);
        return ResponseEntity.status(HttpStatus.OK).body(summaryResponse);
    }

}
