package com.example.course_work.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class ClubCardResponse {
    private Long id;
    private Long membershipId;
    private Float personalDiscount;
    private Integer sessionsLeft;
}
