package com.food.moodtracker.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name="mood",
    uniqueConstraints = {
        @UniqueConstraint(name = "uk_submission_date", columnNames = {"submission_date", "user_id"})
    }
)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Mood {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "mood_category", length = 30, nullable = false)
    @Enumerated(EnumType.STRING)
    private MoodCategory moodCategory;

    @Column(name = "user_id", length = 32)
    private String userId;

    @Column(name = "comment", length = 360)
    private String comment;

    @Column(name = "submission_date", nullable = false)
    private LocalDate submissionDate;

    @Column(name = "updated_at", nullable = false)
    private LocalDateTime updatedAt;

}
