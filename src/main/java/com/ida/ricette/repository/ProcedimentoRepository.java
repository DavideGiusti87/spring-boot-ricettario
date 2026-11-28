package com.ida.ricette.repository;

import com.ida.ricette.model.Procedimento;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface ProcedimentoRepository extends JpaRepository<Procedimento, UUID> {
}
