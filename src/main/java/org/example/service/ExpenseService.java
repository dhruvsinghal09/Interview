package org.example.service;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.example.dto.ExpenseRecordsResponse;
import org.example.dto.ExpenseRequest;
import org.example.dto.ExpenseResponse;
import org.example.entities.ExpenseRecord;
import org.example.entities.User;
import org.example.exceptions.ResourceNotFoundException;
import org.example.repository.ExpenseRepository;
import org.example.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ExpenseService {

    private final UserRepository userRepository;
    private final ExpenseRepository expenseRepository;

    @Transactional
    public ExpenseResponse createExpense(ExpenseRequest request, Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("user does not exists."));
        ExpenseRecord expenseRecord = ExpenseRecord.builder()
                .user(user)
                .title(request.title())
                .amount(request.amount())
                .category(request.category())
                .build();
        ExpenseRecord record = expenseRepository.save(expenseRecord);
        //we can have an outbox table entry for CDC.
        return ExpenseResponse.from(record);
    }

    @Transactional
    public ExpenseRecordsResponse fetchAllExpenses(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("user does not exists."));
        List<ExpenseRecord> allExpenses = expenseRepository.findAllExpenses(userId)
                .orElseThrow(() -> new ResourceNotFoundException("No Record Exists for this user."));
        return ExpenseRecordsResponse.from(allExpenses);
    }
}
