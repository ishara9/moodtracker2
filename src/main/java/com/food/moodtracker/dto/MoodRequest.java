package com.food.moodtracker.dto;

import com.food.moodtracker.entity.MoodCategory;

public record MoodRequest(String userId, MoodCategory moodCategory, String comment) {
}
