package com.example.course_work.model;

import com.example.course_work.exception.ObjectRemovalDenied;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.*;
import org.hibernate.validator.constraints.Length;

import java.util.Date;
import java.util.List;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "trainers")
public class Trainer {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "trainer_id")
    private Long trainerId;

    @NotBlank(message = "Имя не может состоять из одних пробелов")
    @Column(name = "first_name", nullable = false)
    private String firstName;

    @NotBlank(message = "Фамилия не может состоять из одних пробелов")
    @Column(name = "last_name", nullable = false)
    private String lastName;

    @Column
    private String patronymic;

    @Email(message = "Email некорректный")
    @Column(unique = true)
    private String email;

    @Length(min = 11, max = 11, message = "Номер телефона некорректный")
    @Column(unique = true, nullable = false)
    private String phoneNumber;

    @Column(name = "birth_date")
    private Date birthDate;

    @OneToMany(cascade = CascadeType.ALL, mappedBy = "activityTypeId")
    private List<ActivityType> activityTypes;

    @PreRemove
    public void checkReviewAssociationBeforeRemoval() {
        if (!this.activityTypes.isEmpty()) {
            throw new ObjectRemovalDenied();
        }
    }
}
