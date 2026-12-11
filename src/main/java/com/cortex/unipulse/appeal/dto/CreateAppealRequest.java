package com.cortex.unipulse.appeal.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CreateAppealRequest(

        @NotBlank(message = "Текст обращения не должен быть пустым")
        @Size(max = 5000, message = "Текст обращения не должен превышать 5000 символов")
        String message,

        @NotBlank(message = "Укажите корпус")
        @Size(max = 100, message = "Название корпуса слишком длинное")
        String building

) {
}
