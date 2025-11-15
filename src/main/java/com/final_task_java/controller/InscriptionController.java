package com.final_task_java.controller;

import com.final_task_java.dto.InscriptionDTO;
import com.final_task_java.model.Inscription;
import com.final_task_java.service.interfaces.IInscriptionService;
import jakarta.validation.Valid;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/inscriptions")
public class InscriptionController {

    private final IInscriptionService iInscriptionService;
    private final ModelMapper modelMapper;

    public InscriptionController(IInscriptionService iInscriptionService, @Qualifier("defaultMapper") ModelMapper modelMapper){
        this.iInscriptionService = iInscriptionService;
        this.modelMapper = modelMapper;
    }

    private InscriptionDTO convertToDto(Inscription Inscription){
        return modelMapper.map(Inscription,InscriptionDTO.class);
    }

    private Inscription convertToEntity(InscriptionDTO InscriptionDTO){
        return modelMapper.map(InscriptionDTO,Inscription.class);
    }


    //CRUD: List
    @GetMapping
    public ResponseEntity<List<InscriptionDTO>> listAll() throws Exception {

        List<InscriptionDTO> listInscriptions = iInscriptionService.findAll().stream().map(e->convertToDto(e)).toList();

        return ResponseEntity.ok(listInscriptions);
    }

    //CRUD: Fin By Id
    @GetMapping("/{id}")
    public ResponseEntity<InscriptionDTO> findById (@PathVariable Integer id) throws Exception{ //Con PathVariable recuperamos ese dato obtenido en la url

        Inscription obj = iInscriptionService.findById(id);

        return ResponseEntity.ok(convertToDto(obj));
    }

    //CRUD: Insert
    @PostMapping
    public ResponseEntity<InscriptionDTO> save(@Valid @RequestBody InscriptionDTO Inscriptiondto) throws Exception{ //El RequestBody se ocupa de hacer el match entre lo enviado en el JSON y nuestra clase que tenemos en Java

        Inscription obj = iInscriptionService.save(convertToEntity(Inscriptiondto));

        return ResponseEntity.status(HttpStatus.CREATED).body(convertToDto(obj));

    }

    //Metodo para obtener estudiantes por cada curso inscrito
    @GetMapping("/getStudentsByCourseInscription")
    public ResponseEntity<Map<String,List<String>>> getStudentsByCourseInscription(){

        Map<String,List<String>> mapStudentByCourse = iInscriptionService.studentByCourse();

        return ResponseEntity.ok(mapStudentByCourse);
    }

}
