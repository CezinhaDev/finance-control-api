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

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/expenses")
@RequiredArgsConstructor
public class ExpenseController {

    private final ExpenseService service;

    @PostMapping
    public ResponseEntity<ExpenseResponseDTO> create(@RequestBody ExpenseRequestDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.create(dto));
    }

    @GetMapping
    public ResponseEntity<List<ExpenseResponseDTO>> findAll() {
        return ResponseEntity.ok(service.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ExpenseResponseDTO> findById(@PathVariable Long id) {
        return ResponseEntity.ok(service.findById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ExpenseResponseDTO> update(
            @PathVariable Long id, 
            @RequestBody ExpenseRequestDTO dto) {
        return ResponseEntity.ok(service.update(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }

    // 🔍 Filtro por período
    @GetMapping("/filter/period")
    public ResponseEntity<List<ExpenseResponseDTO>> filterByPeriod(
        @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate start,
        @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate end) {

        return ResponseEntity.ok(service.findByPeriod(start, end));
    }

    // 🔍 Filtro por valor
    @GetMapping("/filter/amount")
    public ResponseEntity<List<ExpenseResponseDTO>> filterByAmount(
        @RequestParam BigDecimal min,
        @RequestParam BigDecimal max) {

        return ResponseEntity.ok(service.findByAmount(min, max));
    }
}
