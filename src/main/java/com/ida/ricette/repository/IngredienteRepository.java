package com.ida.ricette.repository;

import com.ida.ricette.model.Ingrediente;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface IngredienteRepository extends JpaRepository<Ingrediente, UUID> {
    Optional<Ingrediente> findByNome(String nome);

}
