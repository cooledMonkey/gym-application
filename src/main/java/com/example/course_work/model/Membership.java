package com.example.course_work.model;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.Check;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "memberships")
@Check(constraints = "cost >= 0 AND sessions_number >= 0")
public class Membership {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "membership_id")
    private Long membershipId;

    @ManyToOne(fetch = FetchType.LAZY, cascade = CascadeType.REMOVE)
    @JoinColumn(name = "activity_type_id")
    private ActivityType activityType;

//    @OneToMany(mappedBy = "membership", fetch = FetchType.LAZY)
//    private List<ClubCard> clubCards;

    @Column(nullable = false)
    private Float cost;

    @Column(name = "sessions_number", nullable = false)
    private Integer sessionsNumber;
}
