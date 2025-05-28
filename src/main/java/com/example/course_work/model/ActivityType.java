package com.example.course_work.model;

import com.example.course_work.exception.ObjectRemovalDenied;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Data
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

    @ManyToOne
    @JoinColumn(name = "trainer_id", nullable = false)
    private Trainer trainer;

    @OneToMany(cascade = CascadeType.PERSIST, mappedBy = "activityType")
    @JsonIgnore
    private List<Membership> memberships  = new ArrayList<>();

    public ActivityType(String name, Trainer trainer, List<Membership> memberships) {
        this.name = name;
        this.trainer = trainer;
        this.memberships = memberships;
    }

    @PreRemove
    public void checkReviewAssociationBeforeRemoval() {
        if (!this.memberships.isEmpty()) {
            throw new ObjectRemovalDenied();
        }
    }
}
