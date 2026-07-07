package com.studyroom.api.controller;

import com.studyroom.api.dto.RecursoRequestDTO;
import com.studyroom.api.dto.RecursoResponseDTO;
import com.studyroom.api.entity.Recurso;
import com.studyroom.api.mapper.RecursoMapper;
import com.studyroom.api.service.RecursoService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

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

}
