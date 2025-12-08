package com.Gastos.Simples.finance_control_api.mappers;

import org.springframework.stereotype.Component;

import com.Gastos.Simples.finance_control_api.DTO.ExpenseRequestDTO;
import com.Gastos.Simples.finance_control_api.DTO.ExpenseResponseDTO;
import com.Gastos.Simples.finance_control_api.entity.Category;
import com.Gastos.Simples.finance_control_api.entity.Expense;

@Component
// Mapper para converter entre Expense entity e Expense DTOs
public class ExpenseMapper {

    public Expense toEntity(ExpenseRequestDTO dto, Category category) {
        Expense e = new Expense();
        e.setDescription(dto.getDescription());
        e.setAmount(dto.getAmount());
        e.setDate(dto.getDate());
        e.setCategory(category);
        return e;
    }

    public ExpenseResponseDTO toDTO(Expense entity) {
        ExpenseResponseDTO dto = new ExpenseResponseDTO();
        dto.setId(entity.getId());
        dto.setDescription(entity.getDescription());
        dto.setAmount(entity.getAmount());
        dto.setDate(entity.getDate());
        dto.setCategoryName(entity.getCategory().getName());
        return dto;
    }
}
