package com.openlab.backend.service;

import com.openlab.backend.entity.Category;
import com.openlab.backend.repository.CategoryRepository;
import jakarta.validation.constraints.NotBlank;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class CategoryService {

    public record CreateCategoryRequest(@NotBlank String name) {}

    private final CategoryRepository repository;

    public CategoryService(CategoryRepository repository) {
        this.repository = repository;
    }

    public List<Category> findAll() {
        return repository.findAll();
    }

    public Category findById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,
                        "Category с ID " + id + " не найдена"));
    }

    public Category create(CreateCategoryRequest req) {
        if (repository.existsByName(req.name())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT,
                    "Категория '" + req.name() + "' уже существует");
        }
        Category category = new Category();
        category.setName(req.name());
        return repository.save(category);
    }

    public Category update(Long id, CreateCategoryRequest req) {
        Category category = findById(id);
        category.setName(req.name());
        return repository.save(category);
    }

    public void delete(Long id) {
        if (!repository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND,
                    "Category с ID " + id + " не найдена");
        }
        repository.deleteById(id);
    }
}
