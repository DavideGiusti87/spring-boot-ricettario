package com.ida.ricette.service.impl;

import com.ida.ricette.dto.request.IngredienteRequest;
import com.ida.ricette.dto.response.IngredienteResponse;
import com.ida.ricette.exception.DuplicateElementException;
import com.ida.ricette.mapper.IngredienteMapper;
import com.ida.ricette.model.Ingrediente;
import com.ida.ricette.repository.IngredienteRepository;
import com.ida.ricette.service.IngredienteService;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.UUID;

@Slf4j
@Service
@AllArgsConstructor
public class IngredienteServiceImpl implements IngredienteService {

    private IngredienteRepository ingredienteRepository;
    private IngredienteMapper ingredienteMapper;

    @Override
    @Transactional
    public IngredienteResponse crea(IngredienteRequest request) {

        Ingrediente ingrediente = ingredienteMapper.toEntity(request);
        log.info("Ricezione nuovo Ingrediente: {}", ingrediente.getNome());

        ingredienteRepository.findByNome(ingrediente.getNome()).ifPresent(ingredienteDb -> {
            log.error("Trovato Ingrediente già esistente: {}", ingrediente);
            throw new DuplicateElementException("nome",String.format("Ingrediente già esistente: %s", ingrediente.getNome()));
        });

        log.debug("Creazione nuovo ingrediente");
        Ingrediente ingredienteDb = ingredienteRepository.save(ingrediente);
        log.info("Ingrediente creato con successo: {}", ingredienteDb);
        return ingredienteMapper.toResponse(ingredienteDb);
    }

    @Override
    @Transactional
    public List<IngredienteResponse> trovaTutti(){

        log.info("Inizio ricerca di tutti gli Ingredienti");
        List<Ingrediente> ingredienteList = ingredienteRepository.findAll();

        log.info("Trovati {} ingredienti", ingredienteList.size());
        return ingredienteMapper.toResponseList(ingredienteList);
    }

    @Override
    @Transactional
    public List<IngredienteResponse> trovaConId(List<UUID> idList){

        log.info("Inizio ricerca di {} Ingredienti", idList.size());
        List<Ingrediente> ingredienteList = ingredienteRepository.findAllById(idList);

        log.info("Trovatì {} Ingredienti di {}", ingredienteList.size(),  idList.size());
        return ingredienteMapper.toResponseList(ingredienteList);
    }


    @Override
    @Transactional
    public IngredienteResponse modifica(UUID id, IngredienteRequest request){
        log.info("Richiesta modifica Ingrediente con ID: {}", id);
        Ingrediente ingredienteDb =  ingredienteRepository.findById(id).orElseThrow(()-> {
            log.error("Nessun Ingrediente trovato con ID: {}", id);
            return new NoSuchElementException("Ingrediente richiesto da modificare non trovato");
        });

        Ingrediente nuovaCategoria = ingredienteMapper.toEntity(request);
        log.debug("Inizio modifica Ingrediente esistente {}, con nuovo Ingrediente {}",ingredienteDb,nuovaCategoria);
        ingredienteDb.setNome(nuovaCategoria.getNome());

        Ingrediente categoriaSalvata = ingredienteRepository.save(ingredienteDb);
        log.info("Ingrediente modificato con successo: {}", ingredienteDb);
        return ingredienteMapper.toResponse(categoriaSalvata);
    }

    @Override
    @Transactional
    public void cancella(UUID id){
        log.info("Richiesta cancellazione Ingrediente con ID: {}", id);
        if(!ingredienteRepository.existsById(id)){
            log.warn("Nessun Ingrediente trovato con ID: {}", id);
        }else {
            log.info("Ingrediente cancellato con successo");
            ingredienteRepository.deleteById(id);
        }
    }

}
