package com.example.course_work.dto;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.validator.constraints.Length;

import java.util.Date;

@Getter
@Setter
@AllArgsConstructor
public class RegisterClientRequest {
    @NotBlank(message = "Имя не может состоять из одних пробелов")
    private String firstName;
    @NotBlank(message = "Фамилия не может состоять из одних пробелов")
    private String lastName;
    private String patronymic;
    @Email(message = "Email некорректный")
    private String email;
    @Length(min = 11, max = 11, message = "Номер телефона должен состоять из 11 цифр")
    @Pattern(regexp = "^[0-9]+$", message = "Номер телефона должен содержать только цифры")
    private String phoneNumber;
    @Past(message = "Дата рождения не должна быть в будущем времени")
    private Date birthDate;
    @NotNull
    private Long membershipId;
}
