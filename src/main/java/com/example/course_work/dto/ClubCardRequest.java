package com.example.course_work.dto;

import jakarta.validation.constraints.PositiveOrZero;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class ClubCardRequest {
    private Long membershipId;
    private Float personalDiscount;
    @PositiveOrZero(message = "Оставшееся количесво занятий не может быть меньше нуля")
    private Integer sessionsLeft;
}
