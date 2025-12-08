package com.Gastos.Simples.finance_control_api.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.Gastos.Simples.finance_control_api.entity.Expense;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Repository
public interface ExpenseRepository extends JpaRepository<Expense, Long> {

    // Custom query methods can be added here as needed
    List<Expense> findByDate(LocalDate date);

    List<Expense> findByDateBetween(LocalDate start, LocalDate end);

    List<Expense> findByAmountBetween(BigDecimal min, BigDecimal max);

    List<Expense> findByCategoryId(Long categoryId);
}
