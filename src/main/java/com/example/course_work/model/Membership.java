package com.example.course_work.model;


import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.Check;

import java.util.List;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "memberships")
@Check(constraints = "cost > 0")
public class Membership {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(name = "membership_id")
    private Long membershipId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "activity_type_id")
    private ActivityType activityType;

    @OneToMany(mappedBy = "membership", fetch = FetchType.LAZY)
    private List<ClubCard> clubCards;

    @Column(nullable = false)
    private Float cost;

    @Column(name = "sessions_number", nullable = false)
    private Integer sessionsNumber;
}
