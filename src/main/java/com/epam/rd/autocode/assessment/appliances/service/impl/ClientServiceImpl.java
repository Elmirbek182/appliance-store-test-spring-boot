package com.epam.rd.autocode.assessment.appliances.service.impl;

import com.epam.rd.autocode.assessment.appliances.model.Client;
import com.epam.rd.autocode.assessment.appliances.repository.ClientRepository;
import com.epam.rd.autocode.assessment.appliances.service.ClientService;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;


@Service
@AllArgsConstructor
public class ClientServiceImpl implements ClientService {

    private ClientRepository repo;

    @Override
    public List<Client> findAll() {
        return repo.findAll();
    }

    @Override
    public Page<Client> findAll(Pageable pageable) {
        return repo.findAll(pageable);
    }

    @Override
    public Optional<Client> findById(Long id) {
        return repo.findById(id);
    }

    @Override
    public Client save(Client client) {
        return repo.save(client);
    }

    @Override
    public void deleteById(Long id) {
        repo.deleteById(id);
    }
}
