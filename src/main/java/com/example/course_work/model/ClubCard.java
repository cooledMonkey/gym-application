package com.example.course_work.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "club_cards")
public class ClubCard {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "club_card_id")
    private Long clubCardId;

    @ManyToOne( fetch = FetchType.LAZY)
    @JoinColumn(name = "membership_id")
    private Membership membership;

    @Column(name = "personal_discount", nullable = false)
    private Float personalDiscount;

    @Column(name = "sessions_left", nullable = false)
    private Integer sessionsLeft;

}
