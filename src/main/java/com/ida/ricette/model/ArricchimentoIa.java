package com.ida.ricette.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.time.Instant;
import java.util.UUID;

@Entity
@Table
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class ArricchimentoIa {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "id_ricetta", nullable = false)
    private Ricetta ricetta;

    @Column(nullable = false)
    private String provider;

    @Column(nullable = false)
    private String modello;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(nullable = false, columnDefinition = "jsonb")
    private String contenuto;

    private String versionePrompt;

    @Column(nullable = false)
    private String stato;

    @CreationTimestamp
    @Column(nullable = false, updatable = false)
    private Instant dataCreazione;
}
