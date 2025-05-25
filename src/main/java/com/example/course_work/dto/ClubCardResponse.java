package com.example.course_work.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@Data
public class ClubCardResponse {
    private Long id;
    private Long membershipId;
    private Float personalDiscount;
    private Integer sessionsLeft;
}
