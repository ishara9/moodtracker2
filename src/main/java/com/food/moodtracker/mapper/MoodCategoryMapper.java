package com.food.moodtracker.mapper;

import com.food.moodtracker.dto.MoodCategoryResponse;
import com.food.moodtracker.entity.MoodCategory;

public class MoodCategoryMapper {

    public static MoodCategoryResponse toResponse(MoodCategory moodCategory) {
        return new MoodCategoryResponse(
                moodCategory.name(),
                moodCategory.getDisplay()
        );
    }
}
