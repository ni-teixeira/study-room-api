package com.studyroom.api.controller;

import com.studyroom.api.dto.RecursoRequestDTO;
import com.studyroom.api.dto.RecursoResponseDTO;
import com.studyroom.api.entity.Recurso;
import com.studyroom.api.mapper.RecursoMapper;
import com.studyroom.api.service.RecursoService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.data.repository.query.Param;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@AllArgsConstructor
@RestController
@RequestMapping("/recursos")
public class RecursoController {

    private final RecursoService service;

    @PostMapping
    public ResponseEntity<RecursoResponseDTO> create(@RequestBody @Valid RecursoRequestDTO request){

        Recurso entity = RecursoMapper.toEntity(request);

        RecursoResponseDTO response = RecursoMapper.toResponse(service.createRecurso(entity));

       return ResponseEntity.status(201).body(response);

   }

   @PutMapping("/{id}")
    public ResponseEntity<RecursoResponseDTO> update(@RequestBody @Valid RecursoRequestDTO request, @PathVariable Long id){

        Recurso entity = RecursoMapper.toEntity(request);

        RecursoResponseDTO response = RecursoMapper.toResponse(service.updateRecurso(id, entity));

       return ResponseEntity.status(200).body(response);

   }

   @GetMapping("/{id}")
    public ResponseEntity<RecursoResponseDTO> getById(@PathVariable Long id){

       Recurso entity = service.getRecursoById(id);

       RecursoResponseDTO response = RecursoMapper.toResponse(entity);

       return ResponseEntity.status(200).body(response);

   }

    @GetMapping()
    public ResponseEntity<List<RecursoResponseDTO>> list(){

        List<Recurso> entity = service.listRecursos();

        List<RecursoResponseDTO> response = entity.stream().map(RecursoMapper::toResponse).toList();

        return ResponseEntity.status(200).body(response);

    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id){

        service.deleteRecurso(id);

        return ResponseEntity.status(204).build();
    }

}
