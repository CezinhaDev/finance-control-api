package com.Gastos.Simples.finance_control_api.mappers;

import org.springframework.stereotype.Component;

import com.Gastos.Simples.finance_control_api.DTO.CategoryRequestDTO;
import com.Gastos.Simples.finance_control_api.DTO.CategoryResponseDTO;
import com.Gastos.Simples.finance_control_api.entity.Category;

@Component
// Mapper para converter entre Category entity e Category DTOs
public class CategoryMapper {

    public Category toEntity(CategoryRequestDTO dto) {
        Category cat = new Category();
        cat.setName(dto.getName());
        cat.setDescription(dto.getDescription());
        return cat;
    }

    public CategoryResponseDTO toDTO(Category entity) {
        CategoryResponseDTO dto = new CategoryResponseDTO();
        dto.setId(entity.getId());
        dto.setName(entity.getName());
        dto.setDescription(entity.getDescription());
        return dto;
    }
}
