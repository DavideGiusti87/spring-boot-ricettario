package com.ida.ricette.repository;

import com.ida.ricette.model.Categoria;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface CategoriaRepository extends JpaRepository<Categoria, UUID> {
    boolean existsByNome(String nome);

    Optional<Categoria> findByNome(String nome);

    Optional<Categoria> findByNomeIgnoreCase(String nome);
}
