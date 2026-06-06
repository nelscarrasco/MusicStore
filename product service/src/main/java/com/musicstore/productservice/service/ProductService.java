package com.musicstore.productservice.service;

import com.musicstore.productservice.dto.ProductRequest;
import com.musicstore.productservice.model.Brand;
import com.musicstore.productservice.model.Category;
import com.musicstore.productservice.model.Product;
import com.musicstore.productservice.repository.BrandRepository;
import com.musicstore.productservice.repository.CategoryRepository;
import com.musicstore.productservice.repository.ProductRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class ProductService {

    private static final Logger logger = LoggerFactory.getLogger(ProductService.class);

    private final ProductRepository  productRepository;
    private final CategoryRepository categoryRepository;
    private final BrandRepository    brandRepository;

    public ProductService(ProductRepository productRepository,
                          CategoryRepository categoryRepository,
                          BrandRepository brandRepository) {
        this.productRepository  = productRepository;
        this.categoryRepository = categoryRepository;
        this.brandRepository    = brandRepository;
    }

    public List<Product> findAll() {
        logger.info("Buscando todos los productos activos");
        return productRepository.findByActiveTrue();
    }

    public Optional<Product> findById(Long id) {
        logger.info("Buscando producto con id: {}", id);
        return productRepository.findById(id);
    }

    public List<Product> findByCategory(Long categoryId) {
        logger.info("Buscando productos por categoria id: {}", categoryId);
        return productRepository.findByCategoryId(categoryId);
    }

    public List<Product> findByBrand(Long brandId) {
        logger.info("Buscando productos por marca id: {}", brandId);
        return productRepository.findByBrandId(brandId);
    }

    public Product save(ProductRequest request) {
        if (productRepository.existsBySku(request.getSku())) {
            throw new RuntimeException("Ya existe un producto con el SKU: "
                    + request.getSku());
        }
        Category category = categoryRepository.findById(request.getCategoryId())
                .orElseThrow(() -> new RuntimeException(
                        "Categoria no encontrada con id: " + request.getCategoryId()));
        Brand brand = brandRepository.findById(request.getBrandId())
                .orElseThrow(() -> new RuntimeException(
                        "Marca no encontrada con id: " + request.getBrandId()));

        Product product = new Product(
                request.getName(),
                request.getDescription(),
                request.getPrice(),
                request.getSku(),
                category,
                brand
        );
        logger.info("Guardando producto: {}", product.getName());
        return productRepository.save(product);
    }

    public Product update(Long id, ProductRequest request) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException(
                        "Producto no encontrado con id: " + id));
        product.setName(request.getName());
        product.setDescription(request.getDescription());
        product.setPrice(request.getPrice());
        if (request.getCategoryId() != null) {
            Category category = categoryRepository.findById(request.getCategoryId())
                    .orElseThrow(() -> new RuntimeException(
                            "Categoria no encontrada con id: " + request.getCategoryId()));
            product.setCategory(category);
        }
        if (request.getBrandId() != null) {
            Brand brand = brandRepository.findById(request.getBrandId())
                    .orElseThrow(() -> new RuntimeException(
                            "Marca no encontrada con id: " + request.getBrandId()));
            product.setBrand(brand);
        }
        logger.info("Actualizando producto con id: {}", id);
        return productRepository.save(product);
    }

    public void delete(Long id) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException(
                        "Producto no encontrado con id: " + id));
        product.setActive(false);
        logger.info("Desactivando producto con id: {}", id);
        productRepository.save(product);
    }
}
