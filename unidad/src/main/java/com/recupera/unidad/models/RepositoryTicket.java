package com.recupera.unidad.models;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RepositoryTicket extends JpaRepository<BeanTicket, Long> {
}
