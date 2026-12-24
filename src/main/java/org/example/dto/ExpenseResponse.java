package org.example.dto;

import org.example.entities.Category;
import org.example.entities.ExpenseRecord;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record ExpenseResponse(Long id, String title, BigDecimal amount, Category category, LocalDateTime date,
                              String createdBy) {

    public static ExpenseResponse from(ExpenseRecord record) {
        return new ExpenseResponse(record.getId(),
                record.getTitle(),
                record.getAmount(),
                record.getCategory(),
                record.getDate(),
                record.getUser().getName());
    }
}
