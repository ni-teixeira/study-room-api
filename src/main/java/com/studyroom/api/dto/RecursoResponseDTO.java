package com.studyroom.api.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class RecursoResponseDTO {

    @NotBlank
    private Long id;
    @NotBlank
    @Size(max = 100)
    private String nome;
    @NotBlank
    @Size(max = 255)
    private String descricao;

}
