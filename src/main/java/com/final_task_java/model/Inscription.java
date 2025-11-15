package com.final_task_java.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Inscription {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idInscription;

    @ManyToOne
    @JoinColumn(name = "id_student", nullable = false, foreignKey = @ForeignKey(name = "fk_inscription_student"))
    private Student student;

    @Column(nullable = false)
    private LocalDateTime date;

    @Column(nullable = false)
    private boolean status;

    @OneToMany(mappedBy = "inscription", cascade = CascadeType.ALL)
    private List<InscriptionDetail> inscriptionDetails;

}
