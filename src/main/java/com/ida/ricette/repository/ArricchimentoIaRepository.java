package com.ida.ricette.repository;

import com.ida.ricette.model.Ricetta;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface ArricchimentoIaRepository extends JpaRepository<Ricetta, UUID> {
}
