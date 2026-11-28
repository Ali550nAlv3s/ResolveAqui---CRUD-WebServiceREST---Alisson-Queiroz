package com.tads.clientes.infrastructure.dto;

import lombok.Data;

import java.time.Instant;

@Data
public class SaveClientDataDTO {
    private final String name;
    private final String cpf;
    private final Double income;
    private final Instant birthDate;
    private final Integer children;
}
