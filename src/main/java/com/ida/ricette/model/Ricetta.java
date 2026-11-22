package com.ida.ricette.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.Instant;
import java.util.UUID;

@Entity
@Table
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class Ricetta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_categoria")
    private Categoria categoria;

    private String titoloOriginale;

    private Integer porzioni;

    private String tempoPreparazioneOriginale;

    private String tempoCotturaOriginale;

    private String metodoCotturaOriginale;

    private String temperaturaOriginale;

    @Column(columnDefinition = "text")
    private String noteOriginali;

    private String fonteOriginale;

    @CreationTimestamp
    @Column(nullable = false, updatable = false)
    private Instant dataInserimento;

    @UpdateTimestamp
    @Column(nullable = false)
    private Instant dataUltimoAggiornamento;
}
