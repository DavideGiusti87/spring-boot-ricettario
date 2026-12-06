package com.ida.ricette.service.impl;

import com.ida.ricette.dto.request.CategoriaRequest;
import com.ida.ricette.dto.response.CategoriaResponse;
import com.ida.ricette.exception.DuplicateElementException;
import com.ida.ricette.mapper.CategoriaMapper;
import com.ida.ricette.model.Categoria;
import com.ida.ricette.repository.CategoriaRepository;
import com.ida.ricette.service.CategoriaService;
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
public class CategoriaServiceImpl implements CategoriaService {

    private CategoriaRepository categoriaRepository;
    private CategoriaMapper categoriaMapper;

    @Override
    @Transactional
    public CategoriaResponse crea(CategoriaRequest request) {

        Categoria categoria = categoriaMapper.toEntity(request);
        log.info("Ricezione nuova Categoria: {}", categoria.getNome());

        categoriaRepository.findByNome(categoria.getNome()).ifPresent(categoriaDb -> {
            log.error("trovata Categoria già esistente: {}", request.nome());
            throw new DuplicateElementException("nome",String.format("Categoria già esistente: %s", categoria.getNome()));

        });

        log.debug("Creazione nuova categoria");
        Categoria categoriaDb = categoriaRepository.save(categoria);
        log.info("Categoria creata con successo: {}", categoriaDb);
        return categoriaMapper.toResponse(categoriaDb);
    }

    @Override
    @Transactional
    public List<CategoriaResponse> trovaTutte(){

        log.info("Inizio ricerca di tutte le categorie");
        List<Categoria> categoriaList = categoriaRepository.findAll();

        log.info("Trovate {} categorie", categoriaList.size());
        return categoriaMapper.toResponseList(categoriaList);
    }

    @Override
    @Transactional
    public List<CategoriaResponse> trovaConId(List<UUID> idList){

        log.info("Inizio ricerca di {} categorie", idList.size());
        List<Categoria> categoriaList = categoriaRepository.findAllById(idList);

        log.info("Trovate {} categorie di {}", categoriaList.size(),  idList.size());
        return categoriaMapper.toResponseList(categoriaList);
    }


    @Override
    @Transactional
    public CategoriaResponse modifica(UUID id, CategoriaRequest request){
        log.info("Richiesta modifica Categoria con ID: {}", id);
        Categoria categoriaDb =  categoriaRepository.findById(id).orElseThrow(()-> {
            log.error("Nessuna Categoria trovata con ID: {}", id);
            return new NoSuchElementException("Categoria da modificare richiesta non trovata");
        });

        Categoria nuovaCategoria = categoriaMapper.toEntity(request);
        log.debug("Inizio modifica categoria esistente {}, con nuova categoria {}",categoriaDb,nuovaCategoria);
        categoriaDb.setNome(nuovaCategoria.getNome());
        categoriaDb.setDescrizione(nuovaCategoria.getDescrizione());

        Categoria categoriaSalvata = categoriaRepository.save(categoriaDb);
        log.info("Categoria modificata con successo: {}", categoriaDb);
        return categoriaMapper.toResponse(categoriaSalvata);
    }

    @Override
    @Transactional
    public void cancella(UUID id){
        log.info("Richiesta cancellazione Categoria con ID: {}", id);
        if(!categoriaRepository.existsById(id)){
            log.warn("Nessuna Categoria trovata con ID: {}", id);
        }else {
            log.info("Categoria cancellata con successo");
            categoriaRepository.deleteById(id);
        }
    }

}
