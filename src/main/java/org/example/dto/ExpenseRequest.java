package org.example.dto;

import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import org.example.entities.Category;
import org.springframework.data.annotation.CreatedDate;

import java.math.BigDecimal;

public record ExpenseRequest(@NotBlank String title,
                             @NotNull @Positive @Digits(integer = 12, fraction = 2) BigDecimal amount,
                             @NotBlank Category category) {
}
