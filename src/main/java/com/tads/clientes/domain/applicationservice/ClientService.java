package com.tads.clientes.domain.applicationservice;

import com.tads.clientes.domain.entity.Client;
import com.tads.clientes.domain.repository.ClientRepository;
import com.tads.clientes.infrastructure.dto.SaveClientDataDTO;
import com.tads.clientes.infrastructure.exception.RequestException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Slf4j
public class ClientService {

    private final ClientRepository clientRepository;

    @Transactional(readOnly = true)
    public Page<Client> findAll(Pageable pageable){
        return clientRepository.findAll(pageable);
    }

    @Transactional(readOnly = true)
    public Client findById(Long id){
        return clientRepository.findById(id)
                .orElseThrow(() -> new RequestException("Client not found: " + id, "ClientNotFound"));
    }

    @Transactional
    public Client createClient(SaveClientDataDTO saveClientData){
        Client client = Client
                .builder()
                .name(saveClientData.getName())
                .cpf(saveClientData.getCpf())
                .income(saveClientData.getIncome())
                .birthDate(saveClientData.getBirthDate())
                .children(saveClientData.getChildren())
                .build();

        clientRepository.save(client);
        log.info("Client created:{}", client);
        return client;
    }

    @Transactional
    public Client updateClient(Long id, SaveClientDataDTO saveClientData){
        Client client = findById(id);

        client.setName(saveClientData.getName());
        client.setCpf(saveClientData.getCpf());
        client.setIncome(saveClientData.getIncome());
        client.setBirthDate(saveClientData.getBirthDate());
        client.setChildren(saveClientData.getChildren());

        clientRepository.save(client);
        log.info("Client updated:{}", client);
        return client;
    }

    @Transactional
    public void deleteClient(Long id){
        Client client = findById(id);
        clientRepository.delete(client);
        log.info("Client deleted:{}", client);
    }
}
