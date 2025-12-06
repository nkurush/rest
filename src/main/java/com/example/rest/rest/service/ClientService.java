package com.example.rest.rest.service;


import com.example.rest.rest.model.Client;

import java.util.List;

public interface ClientService {
    List<Client> findAll();

    com.example.rest.rest.model.Client findById(Long id);

    Client save(Client client);

    Client update(Client client);

    void deleteById(Long id);
}
