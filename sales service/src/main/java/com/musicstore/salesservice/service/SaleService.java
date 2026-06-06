package com.musicstore.salesservice.service;

import com.musicstore.salesservice.dto.ProductDTO;
import com.musicstore.salesservice.model.Sale;
import com.musicstore.salesservice.model.SaleDetail;
import com.musicstore.salesservice.repository.SaleDetailRepository;
import com.musicstore.salesservice.repository.SaleRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Service
public class SaleService {

    private static final Logger logger = LoggerFactory.getLogger(SaleService.class);

    @Value("${services.product.url}")
    private String productServiceUrl;

    @Value("${services.inventory.url}")
    private String inventoryServiceUrl;

    private final SaleRepository       saleRepository;
    private final SaleDetailRepository detailRepository;
    private final RestTemplate         restTemplate;

    public SaleService(SaleRepository saleRepository,
                       SaleDetailRepository detailRepository,
                       RestTemplate restTemplate) {
        this.saleRepository   = saleRepository;
        this.detailRepository = detailRepository;
        this.restTemplate     = restTemplate;
    }

    public List<Sale> findAll() {
        logger.info("Buscando todas las ventas");
        return saleRepository.findAll();
    }

    public Optional<Sale> findById(Long id) {
        logger.info("Buscando venta con id: {}", id);
        return saleRepository.findById(id);
    }

    public List<Sale> findByCustomer(Long customerId) {
        logger.info("Buscando ventas del cliente id: {}", customerId);
        return saleRepository.findByCustomerId(customerId);
    }

    public List<Sale> findByStatus(String status) {
        logger.info("Buscando ventas con estado: {}", status);
        return saleRepository.findByStatus(status);
    }

    public List<SaleDetail> findDetails(Long saleId) {
        logger.info("Buscando detalles de venta id: {}", saleId);
        return detailRepository.findBySaleId(saleId);
    }

    @Transactional
    public Sale save(Sale sale, List<SaleDetail> details) {
        // 1. Validar todos los productos y obtener precios antes de guardar nada
        BigDecimal total = BigDecimal.ZERO;
        for (SaleDetail detail : details) {
            String productUrl = productServiceUrl + "/api/products/" + detail.getProductId();
            try {
                ProductDTO product = restTemplate.getForObject(productUrl, ProductDTO.class);
                if (product == null || product.getPrice() == null) {
                    throw new RuntimeException("Producto ID " + detail.getProductId() + " no encontrado");
                }
                detail.setUnitPrice(product.getPrice());
            } catch (RestClientException e) {
                logger.error("Error al consultar Product Service para producto {}: {}", detail.getProductId(), e.getMessage());
                throw new RuntimeException("No se pudo conectar con el servicio de productos. Intente más tarde.");
            }
            BigDecimal subtotal = detail.getUnitPrice().multiply(BigDecimal.valueOf(detail.getQuantity()));
            total = total.add(subtotal);
        }

        // 2. Guardar la venta y sus detalles
        sale.setTotal(total);
        sale.setStatus("COMPLETED");
        Sale savedSale = saleRepository.save(sale);
        for (SaleDetail detail : details) {
            detail.setSale(savedSale);
            detailRepository.save(detail);
        }

        // 3. Descontar stock en Inventory Service (best-effort, la venta ya está confirmada)
        for (SaleDetail detail : details) {
            String inventoryUrl = inventoryServiceUrl + "/api/inventory/product/" + detail.getProductId() + "/remove";
            Map<String, Object> requestBody = new HashMap<>();
            requestBody.put("cantidad", detail.getQuantity());
            requestBody.put("motivo", "Venta #" + savedSale.getId());
            try {
                restTemplate.put(inventoryUrl, requestBody);
            } catch (RestClientException e) {
                logger.warn("No se pudo descontar stock del producto {} en Inventory Service: {}",
                        detail.getProductId(), e.getMessage());
            }
        }

        logger.info("Venta registrada con id: {}, total: {}", savedSale.getId(), total);
        return savedSale;
    }

    public Sale cancel(Long id) {
        Sale sale = saleRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Venta no encontrada con id: " + id));
        if ("CANCELLED".equals(sale.getStatus())) {
            throw new RuntimeException("La venta ya estaba cancelada");
        }
        sale.setStatus("CANCELLED");
        logger.info("Venta cancelada con id: {}", id);
        return saleRepository.save(sale);
    }
}
