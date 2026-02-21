package com.epam.rd.autocode.assessment.appliances.service;

import com.epam.rd.autocode.assessment.appliances.model.Appliance;
import org.springframework.data.domain.Page;

public interface ApplianceService {

    public Page<Appliance> FindAll(int page, int size, String sortField, String sortDir);

}
