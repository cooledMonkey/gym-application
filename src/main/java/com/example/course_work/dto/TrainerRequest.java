package com.example.course_work.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Past;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Data;
import org.hibernate.validator.constraints.Length;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@Schema(description = "Сущность для создания или обновления тренера")
public class TrainerRequest {
    @NotBlank(message = "Имя не может состоять из одних пробелов")
    private String firstName;
    @NotBlank(message = "Фамилия не может состоять из одних пробелов")
    private String lastName;
    private String patronymic;
    @Schema(example = "example@gmail.com")
    @Email(message = "Email некорректный")
    private String email;
    @Schema(example = "89876543210")
    @Length(min = 11, max = 11, message = "Номер телефона должен состоять из 11 цифр")
    @Pattern(regexp = "^[0-9]+$", message = "Номер телефона должен содержать только цифры")
    private String phoneNumber;
    @Schema(example = "2000-01-01")
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Past(message = "Дата рождения не должна быть в будущем времени")
    private LocalDate birthDate;
}
