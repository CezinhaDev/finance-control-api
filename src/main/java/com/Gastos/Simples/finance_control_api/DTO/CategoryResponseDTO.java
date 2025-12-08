package com.Gastos.Simples.finance_control_api.DTO;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CategoryResponseDTO {
    @Schema(description = "ID da categoria", example = "1", required = true)
    private Long id;
    @Schema(description = "Nome da categoria", example = "Alimentação", required = true)
    private String name;
    @Schema(description = "Descrição da categoria", example = "Gastos com alimentação diária", required = false)
    private String description;
}
