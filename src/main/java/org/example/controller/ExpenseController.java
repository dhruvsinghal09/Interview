package org.example.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.dto.ExpenseRecordsResponse;
import org.example.dto.ExpenseRequest;
import org.example.dto.ExpenseResponse;
import org.example.service.ExpenseService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/expense")
@RequiredArgsConstructor
public class ExpenseController {

    private final ExpenseService expenseService;

    @PostMapping("/{id}/records")
    public ResponseEntity<ExpenseResponse> createExpense(@PathVariable Long id, @Valid @RequestBody ExpenseRequest expenseRequest) {
        ExpenseResponse expense = expenseService.createExpense(expenseRequest, id);
        return ResponseEntity.ok(expense);
    }

    @GetMapping("/{id}/records")
    public ResponseEntity<ExpenseRecordsResponse> getExpenses(@PathVariable Long id) {
        ExpenseRecordsResponse expenseRecordsResponse = expenseService.fetchAllExpenses(id);
        return ResponseEntity.ok(expenseRecordsResponse);
    }
}
