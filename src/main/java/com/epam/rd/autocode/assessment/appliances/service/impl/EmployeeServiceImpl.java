package com.epam.rd.autocode.assessment.appliances.service.impl;

import com.epam.rd.autocode.assessment.appliances.model.Employee;
import com.epam.rd.autocode.assessment.appliances.repository.EmployeeRepository;
import com.epam.rd.autocode.assessment.appliances.service.EmployeeService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
@RequiredArgsConstructor
public class EmployeeServiceImpl implements EmployeeService {

    @Autowired
    private EmployeeRepository repo;

    public Page<Employee> findAll(Pageable pageable) {
        return repo.findAll(pageable);
    }

    public List<Employee> findAll(){
        return repo.findAll();
    }

    public void save(Employee employee) {
        repo.save(employee);
    }

    public void deleteById(Long id) {
        repo.deleteById(id);
    }

    public Employee findById(Long id) {
        return repo.findById(id).orElseThrow(()->new RuntimeException("The employee was not found"));
    }
}
