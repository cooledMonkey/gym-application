package com.example.course_work.model;

import com.example.course_work.exception.ObjectRemovalDenied;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "activity_types")
public class ActivityType {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "activity_type_id")
    private Long activityTypeId;


    @Column(nullable = false, unique = true)
    private String name;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "trainer_id", nullable = false)
    private Trainer trainer;

    @OneToMany(cascade = CascadeType.ALL, mappedBy = "membershipId")
    @JsonIgnore
    private List<Membership> memberships;

    @PreRemove
    public void checkReviewAssociationBeforeRemoval() {
        if (!this.memberships.isEmpty()) {
            throw new ObjectRemovalDenied();
        }
    }
}
