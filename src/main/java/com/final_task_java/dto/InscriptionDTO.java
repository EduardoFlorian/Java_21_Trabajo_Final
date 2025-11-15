package com.final_task_java.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class InscriptionDTO {

    private Integer idInscription;

    @NotNull
    private StudentDTO student;

    @NotNull
    private LocalDateTime date;

    @NotNull
    private boolean status;

    @NotNull
    @JsonManagedReference // Identifica el lado "managed" (el que se debe serializar)
    private List<InscriptionDetailDTO> inscriptionDetails;

}
