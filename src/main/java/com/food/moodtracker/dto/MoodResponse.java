package com.food.moodtracker.dto;

import java.time.LocalDate;

public record MoodResponse(String userId, String moodCategory, String comment, LocalDate submissionDate) {
}
