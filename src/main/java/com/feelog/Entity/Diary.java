package com.feelog.Entity;

import com.feelog.Constant.Emotion;
import com.feelog.Constant.MoodWeather;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@EntityListeners(AuditingEntityListener.class)
@Getter
@Setter
public class Diary {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "member_id")
    private Member member;

    // DB 컬럼: created_date
    @Column(name = "created_date", nullable = false)
    private LocalDate diaryDate;

    // DB 컬럼: emotion
    @Enumerated(EnumType.STRING)
    private Emotion emotion;

    // DB 컬럼: one_line
    @Column(name = "one_line", nullable = false, length = 100)
    private String title;

    // DB 컬럼: mood_weather
    @Enumerated(EnumType.STRING)
    @Column(name = "mood_weather")
    private MoodWeather moodWeather;

    // DB 컬럼: heart_temperature
    @Column(nullable = false)
    private Integer emotionScore;

    // DB 컬럼: content
    @Column(columnDefinition = "TEXT")
    private String content;

    // DB 컬럼: is_public
    @Column(name = "is_public")
    private Boolean publicVisible = false;

    // DB 컬럼: allow_comment
    @Column(name = "allow_comment")
    private Boolean allowComment = false;

    // DB 컬럼: message_to_me
    @Column(name = "message_to_me", length = 500)
    private String noteToMyself;

    // DB 컬럼: created_at
    @CreatedDate
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    // DB 컬럼: updated_at
    @LastModifiedDate
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;
}
