package com.musicstore.userservice.service;

import com.musicstore.userservice.model.Customer;
import com.musicstore.userservice.repository.CustomerRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class CustomerService {

    private static final Logger logger = LoggerFactory.getLogger(CustomerService.class);
    private final CustomerRepository customerRepository;

    public CustomerService(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    public List<Customer> findAll() {
        logger.info("Buscando todos los clientes");
        return customerRepository.findAll();
    }

    public Optional<Customer> findById(Long id) {
        logger.info("Buscando cliente con id: {}", id);
        return customerRepository.findById(id);
    }

    public Customer save(Customer customer) {
        if (customer.getRut() != null
                && customerRepository.existsByRut(customer.getRut())) {
            throw new RuntimeException(
                    "Ya existe un cliente con el RUT: " + customer.getRut());
        }
        logger.info("Guardando cliente: {} {}",
                customer.getFirstName(), customer.getLastName());
        return customerRepository.save(customer);
    }

    public Customer update(Long id, Customer details) {
        Customer customer = customerRepository.findById(id)
                .orElseThrow(() -> new RuntimeException(
                        "Cliente no encontrado con id: " + id));
        customer.setFirstName(details.getFirstName());
        customer.setLastName(details.getLastName());
        customer.setPhone(details.getPhone());
        logger.info("Actualizando cliente con id: {}", id);
        return customerRepository.save(customer);
    }

    public void delete(Long id) {
        if (!customerRepository.existsById(id)) {
            throw new RuntimeException("Cliente no encontrado con id: " + id);
        }
        logger.info("Eliminando cliente con id: {}", id);
        customerRepository.deleteById(id);
    }
}
