package com.cortex.unipulse.appeal.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record UpdateAppealRequest(

        @NotBlank(message = "Текст обращения не должен быть пустым")
        @Size(max = 5000, message = "Текст обращения не должен превышать 5000 символов")
        String message,

        @NotBlank(message = "Укажите категорию")
        @Size(max = 100, message = "Название категории слишком длинное")
        String category,

        @NotBlank(message = "Укажите приоритет")
        String priority,

        @NotBlank(message = "Укажите статус")
        String status,

        @NotBlank(message = "Укажите корпус")
        @Size(max = 100, message = "Название корпуса слишком длинное")
        String building,

        @NotBlank(message = "Укажите ответственное подразделение")
        @Size(max = 100, message = "Название подразделения слишком длинное")
        String responsibleDepartment

) {
}
