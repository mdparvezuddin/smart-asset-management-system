package com.example.demo.serviceimpl;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.entity.Department;
import com.example.demo.entity.Employee;
import com.example.demo.exception.BusinessException;
import com.example.demo.repository.DepartmentRepository;
import com.example.demo.repository.EmployeeRepository;
import com.example.demo.service.EmployeeService;

@Service
public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeRepository employeeRepository;
    private final DepartmentRepository departmentRepository;

    public EmployeeServiceImpl(EmployeeRepository employeeRepository,
                               DepartmentRepository departmentRepository) {
        this.employeeRepository = employeeRepository;
        this.departmentRepository = departmentRepository;
    }

    @Override
    public Employee createEmployee(Employee employee, Long departmentId) {

        employeeRepository.findByEmployeeCodeIgnoreCase(employee.getEmployeeCode())
                .ifPresent(existing -> {
                    throw new BusinessException("Employee code already exists: " + employee.getEmployeeCode());
                });

        employeeRepository.findByEmailIgnoreCase(employee.getEmail())
                .ifPresent(existing -> {
                    throw new BusinessException("Employee email already exists: " + employee.getEmail());
                });

        employeeRepository.findByPhone(employee.getPhone())
                .ifPresent(existing -> {
                    throw new BusinessException("Employee phone already exists: " + employee.getPhone());
                });

        Department department = departmentRepository.findById(departmentId)
                .orElseThrow(() -> new BusinessException("Department not found with id: " + departmentId));

        employee.setDepartment(department);
        employee.setStatus("ACTIVE");
        employee.setCreatedAt(LocalDateTime.now());
        employee.setUpdatedAt(LocalDateTime.now());

        return employeeRepository.save(employee);
    }

    @Override
    public List<Employee> getAllEmployees() {
        return employeeRepository.findAll();
    }

    @Override
    public Employee getEmployeeById(Long id) {
        return employeeRepository.findById(id)
                .orElseThrow(() -> new BusinessException("Employee not found with id: " + id));
    }

    @Override
    public Employee updateEmployee(Long id, Employee employee, Long departmentId) {

        Employee existingEmployee = getEmployeeById(id);

        employeeRepository.findByEmployeeCodeIgnoreCase(employee.getEmployeeCode())
                .ifPresent(existing -> {
                    if (!existing.getEmployeeId().equals(id)) {
                        throw new BusinessException("Employee code already exists: " + employee.getEmployeeCode());
                    }
                });

        employeeRepository.findByEmailIgnoreCase(employee.getEmail())
                .ifPresent(existing -> {
                    if (!existing.getEmployeeId().equals(id)) {
                        throw new BusinessException("Employee email already exists: " + employee.getEmail());
                    }
                });

        employeeRepository.findByPhone(employee.getPhone())
                .ifPresent(existing -> {
                    if (!existing.getEmployeeId().equals(id)) {
                        throw new BusinessException("Employee phone already exists: " + employee.getPhone());
                    }
                });

        Department department = departmentRepository.findById(departmentId)
                .orElseThrow(() -> new BusinessException("Department not found with id: " + departmentId));

        existingEmployee.setEmployeeCode(employee.getEmployeeCode());
        existingEmployee.setFullName(employee.getFullName());
        existingEmployee.setEmail(employee.getEmail());
        existingEmployee.setPhone(employee.getPhone());
        existingEmployee.setDesignation(employee.getDesignation());
        existingEmployee.setJoiningDate(employee.getJoiningDate());
        existingEmployee.setStatus(employee.getStatus());
        existingEmployee.setDepartment(department);
        existingEmployee.setUpdatedAt(LocalDateTime.now());

        return employeeRepository.save(existingEmployee);
    }

    @Override
    public void deleteEmployee(Long id) {
        Employee employee = getEmployeeById(id);
        employeeRepository.delete(employee);
    }
}