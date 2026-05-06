package com.food.moodtracker.repository;

import com.food.moodtracker.entity.Mood;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface MoodRepository extends JpaRepository<Mood, Long> {

    List<Mood> findBySubmissionDateBetween(LocalDate fromDate, LocalDate toDate);
}
