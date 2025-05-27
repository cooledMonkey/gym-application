package com.example.course_work.model;

import com.example.course_work.exception.ObjectRemovalDenied;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.Check;

import java.util.ArrayList;
import java.util.List;

@Data
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "memberships")
@Check(constraints = "cost >= 0 AND sessions_number >= 0")
public class Membership {
    public Membership(ActivityType activityType, Float cost, Integer sessionsNumber, List<ClubCard> clubCards) {
        this.activityType = activityType;
        this.cost = cost;
        this.sessionsNumber = sessionsNumber;
        this.clubCards = clubCards;
    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "membership_id")
    private Long membershipId;

    @ManyToOne
    @JoinColumn(name = "activity_type_id")
    private ActivityType activityType;

    @Column(nullable = false)
    private Float cost;

    @Column(name = "sessions_number", nullable = false)
    private Integer sessionsNumber;

    @OneToMany(cascade = CascadeType.PERSIST, mappedBy = "membership")
    private List<ClubCard> clubCards  = new ArrayList<>();

    @PreRemove
    public void checkReviewAssociationBeforeRemoval() {
        if (!this.clubCards.isEmpty()) {
                throw new ObjectRemovalDenied();
        }
    }
}
