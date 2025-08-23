package com.example.dsclient.services;

import com.example.dsclient.dtos.ClientDTO;
import com.example.dsclient.entities.Client;
import com.example.dsclient.repositories.ClientRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ClientService {
  
  private final ClientRepository repository;
  
  public ClientService(ClientRepository repository) {
    this.repository = repository;
  }
  
  @Transactional(readOnly = true)
  public Page<ClientDTO> findAllPaged(PageRequest pageRequest) {
    Page<Client> list = repository.findAll(pageRequest);
    
    return list.map(ClientDTO::new);
  }
  
}