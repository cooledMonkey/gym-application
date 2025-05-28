package com.example.course_work.model;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.Check;

@Data
@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "club_cards")
@Check(constraints = "personal_discount >= 0 AND personal_discount <= 0.25")
public class ClubCard {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "club_card_id")
    private Long clubCardId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "membership_id")
    private Membership membership;

    @Column(name = "personal_discount", nullable = false)
    private Float personalDiscount = 0F;

    @Column(name = "sessions_left", nullable = false)
    private Integer sessionsLeft;
}
