package com.studyroom.api.service;

import com.studyroom.api.entity.Recurso;
import com.studyroom.api.exception.ResourceAlreadyExistsException;
import com.studyroom.api.exception.ResourceNotFoundException;
import com.studyroom.api.repository.RecursoRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@AllArgsConstructor
public class RecursoService {

    private final RecursoRepository repository;

    public Recurso createRecurso(Recurso recurso){

        if(repository.existsByNome(recurso.getNome())){
            throw new ResourceAlreadyExistsException("Este nome já existe");
        }

        return repository.save(recurso);

    }

    public List<Recurso> listRecursos(){
       return repository.findAll();
    }

    public Recurso getRecursoById(Long id){

        Optional<Recurso> recursoOptional = repository.findById(id);

        if(recursoOptional.isEmpty()){
            throw new ResourceNotFoundException("Recurso não encontrado");
        }

        return recursoOptional.get();
    }

    public Recurso updateRecurso(Long id, Recurso recurso){

        Optional<Recurso> recursoOptional = repository.findById(id);

        if(recursoOptional.isEmpty()){
            throw new ResourceNotFoundException("Recurso não encontrado");
        }

        recursoOptional.get().setNome(recurso.getNome());
        recursoOptional.get().setDescricao(recurso.getDescricao());

        return repository.save(recursoOptional.get());
    }

    public void deleteRecurso(Long id){
        Recurso recurso = getRecursoById(id);

        repository.deleteById(recurso.getId());
    }

}
