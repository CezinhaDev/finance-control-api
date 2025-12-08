package com.Gastos.Simples.finance_control_api.controllers;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.Gastos.Simples.finance_control_api.DTO.ExpenseRequestDTO;
import com.Gastos.Simples.finance_control_api.DTO.ExpenseResponseDTO;
import com.Gastos.Simples.finance_control_api.service.ExpenseService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;

@Tag(name = "Despesas", description = "Endpoints para gerenciamento de despesas")
@RestController
@RequestMapping("/expenses")
@RequiredArgsConstructor
public class ExpenseController {

    private final ExpenseService service;

    @Operation(summary = "Criar uma despesa", description = "Cria uma nova despesa")
    @PostMapping
    public ResponseEntity<ExpenseResponseDTO> create(@RequestBody ExpenseRequestDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.create(dto));
    }

    @Operation(summary = "Listar despesas", description = "Retorna todas as despesas cadastradas")
    @GetMapping
    public ResponseEntity<List<ExpenseResponseDTO>> findAll() {
        return ResponseEntity.ok(service.findAll());
    }

    @Operation(summary = "Buscar despesa por ID", description = "Retorna uma despesa pelo seu ID")
    @GetMapping("/{id}")
    public ResponseEntity<ExpenseResponseDTO> findById(@PathVariable Long id) {
        return ResponseEntity.ok(service.findById(id));
    }

    @Operation(summary = "Atualizar uma despesa", description = "Atualiza uma despesa existente pelo seu ID")
    @PutMapping("/{id}")
    public ResponseEntity<ExpenseResponseDTO> update(
            @PathVariable Long id, 
            @RequestBody ExpenseRequestDTO dto) {
        return ResponseEntity.ok(service.update(id, dto));
    }

    @Operation(summary = "Deletar uma despesa", description = "Deleta uma despesa existente pelo seu ID")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }

    // 🔍 Filtro por período
    @Operation(summary = "Filtrar despesas por período", description = "Retorna despesas dentro de um intervalo de datas")
    @GetMapping("/filter/period")
    public ResponseEntity<List<ExpenseResponseDTO>> filterByPeriod(
        @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate start,
        @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate end) {

        return ResponseEntity.ok(service.findByPeriod(start, end));
    }

    // 🔍 Filtro por valor
    @Operation(summary = "Filtrar despesas por valor", description = "Retorna despesas dentro de um intervalo de valores")
    @GetMapping("/filter/amount")
    public ResponseEntity<List<ExpenseResponseDTO>> filterByAmount(
        @RequestParam BigDecimal min,
        @RequestParam BigDecimal max) {

        return ResponseEntity.ok(service.findByAmount(min, max));
    }
}
