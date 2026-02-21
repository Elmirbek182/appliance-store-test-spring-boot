package com.epam.rd.autocode.assessment.appliances.service.impl;

import com.epam.rd.autocode.assessment.appliances.model.Manufacturer;
import com.epam.rd.autocode.assessment.appliances.repository.ManufacturerRepository;
import com.epam.rd.autocode.assessment.appliances.service.ManufacturerService;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Component;

import java.util.List;

@AllArgsConstructor
@Component
public class ManufacturerServiceImpl implements ManufacturerService {

    private ManufacturerRepository repo;

    public Page<Manufacturer> findAll(Pageable pageable) {
        return repo.findAll(pageable);
    }

    public void save( Manufacturer manufacturer) {
        repo.save(manufacturer);
    }
    public List<Manufacturer> findAll() {
        return repo.findAll();
    }
}
