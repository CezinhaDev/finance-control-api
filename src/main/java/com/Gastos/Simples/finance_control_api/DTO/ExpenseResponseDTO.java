package com.Gastos.Simples.finance_control_api.DTO;

import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;

import io.swagger.v3.oas.annotations.media.Schema;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ExpenseResponseDTO {
    @Schema(description = "ID da despesa", example = "1", required = true)
    private Long id;
    @Schema(description = "Descrição da despesa", example = "Almoço no restaurante", required = true)
    private String description;
    @Schema(description = "Valor da despesa", example = "50.00", required = true)
    private BigDecimal amount;
    @Schema(description = "Data da despesa", example = "2024-04-27", required = true)
    private LocalDate date;
    @Schema(description = "Nome da categoria da despesa", example = "Alimentação", required = true)
    private String categoryName;
}
