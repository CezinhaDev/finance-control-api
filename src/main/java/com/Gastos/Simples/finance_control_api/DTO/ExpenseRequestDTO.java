package com.Gastos.Simples.finance_control_api.DTO;

import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ExpenseRequestDTO {
    private String description;
    private BigDecimal amount;
    private LocalDate date;
    private Long categoryId;
}
