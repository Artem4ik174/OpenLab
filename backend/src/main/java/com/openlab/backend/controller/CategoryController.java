package com.openlab.backend.controller;

import com.openlab.backend.entity.Category;
import com.openlab.backend.service.CategoryService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/categories")
public class CategoryController {

    private final CategoryService service;

    public CategoryController(CategoryService service) {
        this.service = service;
    }

    @GetMapping
    public List<Category> index() {
        return service.findAll();
    }
}
