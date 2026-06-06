package com.musicstore.productservice.service;

import com.musicstore.productservice.model.Brand;
import com.musicstore.productservice.repository.BrandRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class BrandService {

    private static final Logger logger = LoggerFactory.getLogger(BrandService.class);

    private final BrandRepository brandRepository;

    public BrandService(BrandRepository brandRepository) {
        this.brandRepository = brandRepository;
    }

    public List<Brand> findAll() {
        logger.info("Buscando todas las marcas");
        return brandRepository.findAll();
    }

    public Optional<Brand> findById(Long id) {
        logger.info("Buscando marca con id: {}", id);
        return brandRepository.findById(id);
    }

    public Brand save(Brand brand) {
        if (brandRepository.existsByName(brand.getName())) {
            throw new RuntimeException("Ya existe una marca con ese nombre: "
                    + brand.getName());
        }
        logger.info("Guardando marca: {}", brand.getName());
        return brandRepository.save(brand);
    }

    public Brand update(Long id, Brand brandDetails) {
        Brand brand = brandRepository.findById(id)
                .orElseThrow(() -> new RuntimeException(
                        "Marca no encontrada con id: " + id));
        brand.setName(brandDetails.getName());
        brand.setCountryOrigin(brandDetails.getCountryOrigin());
        logger.info("Actualizando marca con id: {}", id);
        return brandRepository.save(brand);
    }

    public void delete(Long id) {
        if (!brandRepository.existsById(id)) {
            throw new RuntimeException("Marca no encontrada con id: " + id);
        }
        logger.info("Eliminando marca con id: {}", id);
        brandRepository.deleteById(id);
    }
}
