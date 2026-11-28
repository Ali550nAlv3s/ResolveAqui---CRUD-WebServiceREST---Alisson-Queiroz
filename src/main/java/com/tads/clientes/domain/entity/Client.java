package com.tads.clientes.domain.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.Instant;

@Builder
@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "client")
public class Client {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "name", nullable = false, length = 80)
    private String name;

    @Column(name = "cpf", nullable = false, length = 11)
    private String cpf;

    @Column(name = "income")
    private Double income;

    @Column(name = "birth_date")
    private Instant birthDate;

    @Column(name = "children")
    private Integer children;
}
