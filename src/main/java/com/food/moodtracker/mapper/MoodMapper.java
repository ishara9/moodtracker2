package com.food.moodtracker.mapper;

import com.food.moodtracker.dto.MoodRequest;
import com.food.moodtracker.dto.MoodResponse;
import com.food.moodtracker.entity.Mood;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.springframework.data.domain.Page;

@Mapper(componentModel = "spring")
public interface MoodMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "submissionDate", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    Mood toEntity(MoodRequest moodRequest);

    MoodResponse toResponse(Mood mood);

    default Page<MoodResponse> toResponseList(Page<Mood> moods) {
        return moods.map(this::toResponse);
    }
}
