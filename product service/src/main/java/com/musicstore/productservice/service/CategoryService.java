package com.musicstore.productservice.service;

import com.musicstore.productservice.model.Category;
import com.musicstore.productservice.repository.CategoryRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class CategoryService {

    private static final Logger logger = LoggerFactory.getLogger(CategoryService.class);

    private final CategoryRepository categoryRepository;

    public CategoryService(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    public List<Category> findAll() {
        logger.info("Buscando todas las categorias");
        return categoryRepository.findAll();
    }

    public Optional<Category> findById(Long id) {
        logger.info("Buscando categoria con id: {}", id);
        return categoryRepository.findById(id);
    }

    public Category save(Category category) {
        if (categoryRepository.existsByName(category.getName())) {
            throw new RuntimeException("Ya existe una categoria con ese nombre: "
                    + category.getName());
        }
        logger.info("Guardando categoria: {}", category.getName());
        return categoryRepository.save(category);
    }

    public Category update(Long id, Category categoryDetails) {
        Category category = categoryRepository.findById(id)
                .orElseThrow(() -> new RuntimeException(
                        "Categoria no encontrada con id: " + id));
        category.setName(categoryDetails.getName());
        category.setDescription(categoryDetails.getDescription());
        logger.info("Actualizando categoria con id: {}", id);
        return categoryRepository.save(category);
    }

    public void delete(Long id) {
        if (!categoryRepository.existsById(id)) {
            throw new RuntimeException("Categoria no encontrada con id: " + id);
        }
        logger.info("Eliminando categoria con id: {}", id);
        categoryRepository.deleteById(id);
    }
}
