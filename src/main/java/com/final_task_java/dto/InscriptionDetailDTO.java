package com.final_task_java.dto;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.final_task_java.model.Course;
import com.final_task_java.model.Inscription;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class InscriptionDetailDTO {

    private Integer idInscriptionDetail;

    @JsonBackReference //Identifica el lado "back" (el que se debe omitir de la serialización)
    private InscriptionDTO inscription;

    @NotNull
    private CourseDTO course;

    @NotNull
    private String classroom;

}
