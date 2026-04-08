package com.proyecto.repository;

import com.proyecto.model.Consola;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ConsolaRepository extends JpaRepository<Consola, Long> {
}