package com.final_task_java.controller;

import com.final_task_java.dto.StudentDTO;
import com.final_task_java.model.Student;
import com.final_task_java.service.interfaces.IStudentService;
import jakarta.validation.Valid;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/students")
public class StudentController {

    private final IStudentService iStudentService;
    private final ModelMapper modelMapper;

    public StudentController(IStudentService iStudentService, @Qualifier("defaultMapper") ModelMapper modelMapper){
        this.iStudentService = iStudentService;
        this.modelMapper = modelMapper;
    }

    private StudentDTO convertToDto(Student student){
        return modelMapper.map(student,StudentDTO.class);
    }

    private Student convertToEntity(StudentDTO studentDTO){
        return modelMapper.map(studentDTO,Student.class);
    }


    //CRUD: List
    @GetMapping
    public ResponseEntity<List<StudentDTO>> listAll() throws Exception {

        List<StudentDTO> listStudents = iStudentService.findAll().stream().map(e->convertToDto(e)).toList();

        return ResponseEntity.ok(listStudents);
    }

    //CRUD: Fin By Id
    @GetMapping("/{id}")
    public ResponseEntity<StudentDTO> findById (@PathVariable Integer id) throws Exception{ //Con PathVariable recuperamos ese dato obtenido en la url

        Student obj = iStudentService.findById(id);

        return ResponseEntity.ok(convertToDto(obj));
    }

    //CRUD: Insert
    @PostMapping
    public ResponseEntity<StudentDTO> save(@Valid @RequestBody StudentDTO Studentdto) throws Exception{ //El RequestBody se ocupa de hacer el match entre lo enviado en el JSON y nuestra clase que tenemos en Java

        Student obj = iStudentService.save(convertToEntity(Studentdto));

        return ResponseEntity.status(HttpStatus.CREATED).body(convertToDto(obj));
    }

    //CRUD: Update
    @PutMapping("/{id}")
    public ResponseEntity<StudentDTO> update(@PathVariable Integer id, @Valid @RequestBody StudentDTO Studentdto) throws Exception{

        Student obj = iStudentService.update(id,convertToEntity(Studentdto));

        return ResponseEntity.ok(convertToDto(obj));
    }

    //CRUD: Delete
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) throws Exception {

        iStudentService.delete(id);

        return ResponseEntity.noContent().build();
    }

    //Ordenar descendente por edad
    @GetMapping("/orderByAgeDesc")
    public ResponseEntity<List<StudentDTO>> listAllOrderByAgeDesc() throws Exception{

        List<StudentDTO> listOrderStudents = iStudentService.findAllOrderDesc().stream().map(e->convertToDto(e)).toList();

        return ResponseEntity.ok(listOrderStudents);
    }

}
