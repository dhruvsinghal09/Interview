package org.example.repository;

import org.example.entities.ExpenseRecord;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;


public interface ExpenseRepository extends JpaRepository<ExpenseRecord, Long> {

    @Query("SELECT e FROM ExpenseRecord e JOIN FETCH e.user WHERE e.user.id = :userId ORDER BY e.date")
    Optional<List<ExpenseRecord>> findAllExpenses(@Param("userId") Long userId);
}
