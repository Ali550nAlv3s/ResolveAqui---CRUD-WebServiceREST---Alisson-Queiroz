package com.tads.clientes.infrastructure.exception;

import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
public class RestError {
    private final String errorCode;
    private final String errorMessage;
    private final List<String> details;
    private final String status;
    private final String path;
}
