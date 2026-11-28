package com.tads.clientes.infrastructure.dto;

import com.tads.clientes.domain.entity.Client;
import lombok.Data;

import java.time.Instant;

@Data
public class ClientDTO {

    private final Long id;
    private final String name;
    private final String cpf;
    private final Double income;
    private final Instant birthDate;
    private final Integer children;

    public static ClientDTO create(Client client){
        return new ClientDTO(
                client.getId(),
                client.getName(),
                client.getCpf(),
                client.getIncome(),
                client.getBirthDate(),
                client.getChildren()
        );
    }
}
