package com.Gastos.Simples.finance_control_api.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.Gastos.Simples.finance_control_api.DTO.CategoryRequestDTO;
import com.Gastos.Simples.finance_control_api.DTO.CategoryResponseDTO;
import com.Gastos.Simples.finance_control_api.entity.Category;
import com.Gastos.Simples.finance_control_api.exceptions.ResourceNotFoundException;
import com.Gastos.Simples.finance_control_api.mappers.CategoryMapper;
import com.Gastos.Simples.finance_control_api.repository.CategoryRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CategoryService {

    private final CategoryRepository repository;
    private final CategoryMapper mapper;

    public CategoryResponseDTO create(CategoryRequestDTO dto) {
        if (repository.existsByName(dto.getName())) {
            throw new RuntimeException("Categoria já existe");
        }

        Category category = mapper.toEntity(dto);
        category = repository.save(category);

        return mapper.toDTO(category);
    }

    public List<CategoryResponseDTO> findAll() {
        return repository.findAll()
                .stream()
                .map(mapper::toDTO)
                .toList();
    }

    public CategoryResponseDTO findById(Long id) {
        Category category = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Categoria não encontrada"));
        return mapper.toDTO(category);
    }

    public CategoryResponseDTO update(Long id, CategoryRequestDTO dto) {
        Category category = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Categoria não encontrada"));

        category.setName(dto.getName());
        category.setDescription(dto.getDescription());

        return mapper.toDTO(repository.save(category));
    }

    public void delete(Long id) {
        if (!repository.existsById(id)) {
            throw new ResourceNotFoundException("Categoria não encontrada");
        }
        repository.deleteById(id);
    }
}
