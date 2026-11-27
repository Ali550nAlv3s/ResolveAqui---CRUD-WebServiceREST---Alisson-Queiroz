package com.tads.clientcrud.repository;

import com.tads.clientcrud.entity.Client;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClientRepository extends JpaRepository<Client, Long> {

}
