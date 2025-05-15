package com.example.course_work.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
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

//    @OneToOne(optional=false, mappedBy = "clubCard")
//    @JsonIgnore
//    private Client client;

    @ManyToOne(cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JoinColumn(name = "membership_id")
    @JsonIgnore
    private Membership membership;

    @Column(name = "personal_discount", nullable = false)
    private Float personalDiscount;

    @Column(name = "sessions_left", nullable = false)
    private Integer sessionsLeft;
}
