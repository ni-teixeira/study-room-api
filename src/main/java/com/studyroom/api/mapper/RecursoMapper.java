package com.studyroom.api.mapper;

import com.studyroom.api.dto.RecursoRequestDTO;
import com.studyroom.api.dto.RecursoResponseDTO;
import com.studyroom.api.entity.Recurso;
import lombok.NoArgsConstructor;

@NoArgsConstructor
public final class RecursoMapper {

    private RecursoMapper(){}

    public static Recurso toEntity(RecursoRequestDTO dto){

        Recurso recurso = new Recurso();

        recurso.setNome(dto.getNome());
        recurso.setDescricao(dto.getDescricao());

        return recurso;
    }

    public static RecursoResponseDTO toResponse(Recurso recurso){

        RecursoResponseDTO dto = new RecursoResponseDTO();

        dto.setId(recurso.getId());
        dto.setNome(recurso.getNome());
        dto.setDescricao(recurso.getDescricao());

        return dto;
    }

}