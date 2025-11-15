package com.final_task_java.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class InscriptionDetail {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idInscriptionDetail;

    @ManyToOne
    @JoinColumn(name = "id_inscription", nullable = false, foreignKey = @ForeignKey(name = "fk_inscriptiondetail_inscription"))
    private Inscription inscription;

    @ManyToOne
    @JoinColumn(name = "id_course", nullable = false, foreignKey = @ForeignKey(name = "fk_inscriptiondetail_course"))
    private Course course;

    @Column(nullable = false, length = 20)
    private String classroom;

}
