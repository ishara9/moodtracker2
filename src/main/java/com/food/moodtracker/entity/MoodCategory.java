package com.food.moodtracker.entity;

import lombok.Getter;

@Getter
public enum MoodCategory {

    HAPPY("Happy", 6),
    NORMAL("Just normal really",5),
    BEH("Disgust", 4),
    BIT("A bit \"meh\"", 3),
    GRUMPY("Grumpy",2),
    STRESS("Stressed out – not a happy camper", 1);

    private final String display;
    private final int score;

    MoodCategory(String display, int score) {
        this.display = display;
        this.score = score;
    }
}
