package com.Gastos.Simples.finance_control_api.service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Service;

import com.Gastos.Simples.finance_control_api.DTO.ExpenseRequestDTO;
import com.Gastos.Simples.finance_control_api.DTO.ExpenseResponseDTO;
import com.Gastos.Simples.finance_control_api.entity.Category;
import com.Gastos.Simples.finance_control_api.entity.Expense;
import com.Gastos.Simples.finance_control_api.exceptions.ResourceNotFoundException;
import com.Gastos.Simples.finance_control_api.mappers.ExpenseMapper;
import com.Gastos.Simples.finance_control_api.repository.CategoryRepository;
import com.Gastos.Simples.finance_control_api.repository.ExpenseRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ExpenseService {

    private final ExpenseRepository repository;
    private final CategoryRepository categoryRepository;
    private final ExpenseMapper mapper;

    public ExpenseResponseDTO create(ExpenseRequestDTO dto) {
        Category category = categoryRepository.findById(dto.getCategoryId())
                .orElseThrow(() -> new ResourceNotFoundException("Categoria não encontrada"));

        Expense expense = mapper.toEntity(dto, category);
        expense = repository.save(expense);

        return mapper.toDTO(expense);
    }

    public List<ExpenseResponseDTO> findAll() {
        return repository.findAll()
                .stream()
                .map(mapper::toDTO)
                .toList();
    }

    public ExpenseResponseDTO findById(Long id) {
        Expense expense = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Despesa não encontrada"));

        return mapper.toDTO(expense);
    }

    public ExpenseResponseDTO update(Long id, ExpenseRequestDTO dto) {
        Expense expense = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Despesa não encontrada"));

        Category category = categoryRepository.findById(dto.getCategoryId())
                .orElseThrow(() -> new ResourceNotFoundException("Categoria não encontrada"));

        expense.setDescription(dto.getDescription());
        expense.setAmount(dto.getAmount());
        expense.setDate(dto.getDate());
        expense.setCategory(category);

        return mapper.toDTO(repository.save(expense));
    }

    public void delete(Long id) {
        if (!repository.existsById(id)) {
            throw new ResourceNotFoundException("Despesa não encontrada");
        }
        repository.deleteById(id);
    }

    // ✅ Filtro por período
    public List<ExpenseResponseDTO> findByPeriod(LocalDate start, LocalDate end) {
        return repository.findByDateBetween(start, end)
                .stream()
                .map(mapper::toDTO)
                .toList();
    }

    // ✅ Filtro por valor
    public List<ExpenseResponseDTO> findByAmount(BigDecimal min, BigDecimal max) {
        return repository.findByAmountBetween(min, max)
                .stream()
                .map(mapper::toDTO)
                .toList();
    }
}
