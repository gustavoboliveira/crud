package com.dvsuperior.crud.services;

import com.dvsuperior.crud.dto.ClientDTO;
import com.dvsuperior.crud.entities.Client;
import com.dvsuperior.crud.repositories.ClientRepository;
import com.dvsuperior.crud.services.exceptions.ResourceNotFoundException;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ClientService {

    private final ClientRepository clientRepository;

    @Transactional(readOnly = true)
    public Page<ClientDTO> findAll(Pageable pageable) {
        final var clients = clientRepository.findAll(pageable);
        return clients.map(this::entityToDTO);
    }

    @Transactional(readOnly = true)
    public ClientDTO findById(Long id) {
        return clientRepository.findById(id)
                .map(this::entityToDTO)
                .orElseThrow(() -> new ResourceNotFoundException("Cliente não encontrado."));
    }

    @Transactional
    public ClientDTO insert(ClientDTO dto) {
        final var client = new Client();
        clientRepository.save(dtoToEntity(client, dto));

        return entityToDTO(client);
    }

    @Transactional
    public void update(Long id, ClientDTO dto) {
        if (!clientRepository.existsById(id))
            throw new ResourceNotFoundException("Cliente não encontrado.");

        final var client = clientRepository.getReferenceById(id);
        clientRepository.save(dtoToEntity(client, dto));
    }

    @Transactional
    public void delete(Long id) {
        if (!clientRepository.existsById(id))
            throw new ResourceNotFoundException("Cliente não encontrado.");

        clientRepository.deleteById(id);
    }

    private ClientDTO entityToDTO(Client client) {
        return new ClientDTO(
                client.getId(),
                client.getName(),
                client.getCpf(),
                client.getIncome(),
                client.getBirthDate(),
                client.getChildren());
    }

    private Client dtoToEntity(Client client, ClientDTO dto) {
        client.setName(dto.getName());
        client.setCpf(dto.getCpf());
        client.setIncome(dto.getIncome());
        client.setBirthDate(dto.getBirthDate());
        client.setChildren(dto.getChildren());
        return client;
    }
}
