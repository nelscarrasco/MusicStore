package com.musicstore.userservice.service;

import com.musicstore.userservice.model.Employee;
import com.musicstore.userservice.repository.EmployeeRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class EmployeeService {

    private static final Logger logger = LoggerFactory.getLogger(EmployeeService.class);
    private final EmployeeRepository employeeRepository;

    public EmployeeService(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    public List<Employee> findAll() {
        logger.info("Buscando todos los empleados");
        return employeeRepository.findAll();
    }

    public Optional<Employee> findById(Long id) {
        logger.info("Buscando empleado con id: {}", id);
        return employeeRepository.findById(id);
    }

    public Employee save(Employee employee) {
        if (employee.getRut() != null
                && employeeRepository.existsByRut(employee.getRut())) {
            throw new RuntimeException(
                    "Ya existe un empleado con el RUT: " + employee.getRut());
        }
        logger.info("Guardando empleado: {} {}",
                employee.getFirstName(), employee.getLastName());
        return employeeRepository.save(employee);
    }

    public Employee update(Long id, Employee details) {
        Employee employee = employeeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException(
                        "Empleado no encontrado con id: " + id));
        employee.setFirstName(details.getFirstName());
        employee.setLastName(details.getLastName());
        employee.setPosition(details.getPosition());
        logger.info("Actualizando empleado con id: {}", id);
        return employeeRepository.save(employee);
    }

    public void delete(Long id) {
        if (!employeeRepository.existsById(id)) {
            throw new RuntimeException("Empleado no encontrado con id: " + id);
        }
        logger.info("Eliminando empleado con id: {}", id);
        employeeRepository.deleteById(id);
    }
}
