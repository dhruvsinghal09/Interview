package org.example.dto;

import org.example.entities.ExpenseRecord;

import java.util.List;

public record ExpenseRecordsResponse(List<ExpenseResponse> responses) {

    public static ExpenseRecordsResponse from(List<ExpenseRecord> expenseRecords) {
        List<ExpenseResponse> expenseResponses = expenseRecords.stream()
                .map(record -> new ExpenseResponse(record.getId(),
                        record.getTitle(),
                        record.getAmount(),
                        record.getCategory(),
                        record.getDate(),
                        record.getUser().getName()))
                .toList();
        return new ExpenseRecordsResponse(expenseResponses);
    }
}
