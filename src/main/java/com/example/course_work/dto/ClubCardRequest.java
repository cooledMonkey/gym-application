package com.example.course_work.dto;

import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@Data
public class ClubCardRequest {
    private Long membershipId;
    @DecimalMin(value = "0.0", message = "Значение должно быть положительным")
    @DecimalMax(value = "0.25", message = "Значение должно быть меньше или равно 0.25")
    private Float personalDiscount;
    @PositiveOrZero(message = "Оставшееся количесво занятий не может быть меньше нуля")
    private Integer sessionsLeft;
}
