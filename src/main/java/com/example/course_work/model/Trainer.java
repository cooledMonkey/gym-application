package com.example.course_work.model;

import com.example.course_work.exception.ObjectRemovalDenied;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.util.List;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "trainers")
@Data
public class Trainer {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "trainer_id")
    private Long trainerId;

    @Column(name = "first_name", nullable = false)
    private String firstName;

    @Column(name = "last_name", nullable = false)
    private String lastName;

    @Column
    private String patronymic;

    @Column(unique = true)
    private String email;

    @Column(unique = true, nullable = false)
    private String phoneNumber;

    @Column(name = "birth_date")
    private LocalDate birthDate;

    @OneToMany(cascade = CascadeType.ALL, mappedBy = "activityTypeId")
    private List<ActivityType> activityTypes;

    @PreRemove
    public void checkReviewAssociationBeforeRemoval() {
        if (!this.activityTypes.isEmpty()) {
            throw new ObjectRemovalDenied();
        }
    }
}
