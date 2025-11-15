package com.final_task_java.controller;

import com.final_task_java.dto.CourseDTO;
import com.final_task_java.model.Course;
import com.final_task_java.service.interfaces.ICourseService;
import jakarta.validation.Valid;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/courses")
public class CourseController {

    private final ICourseService iCourseService;
    private final ModelMapper modelMapper;

    public CourseController(ICourseService iCourseService, @Qualifier("defaultMapper") ModelMapper modelMapper){
        this.iCourseService = iCourseService;
        this.modelMapper = modelMapper;
    }

    private CourseDTO convertToDto(Course Course){
        return modelMapper.map(Course,CourseDTO.class);
    }

    private Course convertToEntity(CourseDTO CourseDTO){
        return modelMapper.map(CourseDTO,Course.class);
    }


    //CRUD: List
    @GetMapping
    public ResponseEntity<List<CourseDTO>> listAll() throws Exception {

        List<CourseDTO> listCourses = iCourseService.findAll().stream().map(e->convertToDto(e)).toList();

        return ResponseEntity.ok(listCourses);
    }

    //CRUD: Fin By Id
    @GetMapping("/{id}")
    public ResponseEntity<CourseDTO> findById (@PathVariable Integer id) throws Exception{ //Con PathVariable recuperamos ese dato obtenido en la url

        Course obj = iCourseService.findById(id);

        return ResponseEntity.ok(convertToDto(obj));
    }

    //CRUD: Insert
    @PostMapping
    public ResponseEntity<CourseDTO> save(@Valid @RequestBody CourseDTO Coursedto) throws Exception{ //El RequestBody se ocupa de hacer el match entre lo enviado en el JSON y nuestra clase que tenemos en Java

        Course obj = iCourseService.save(convertToEntity(Coursedto));

        return ResponseEntity.status(HttpStatus.CREATED).body(convertToDto(obj));
    }

    //CRUD: Update
    @PutMapping("/{id}")
    public ResponseEntity<CourseDTO> update(@PathVariable Integer id, @Valid @RequestBody CourseDTO Coursedto) throws Exception{

        Course obj = iCourseService.update(id,convertToEntity(Coursedto));

        return ResponseEntity.ok(convertToDto(obj));
    }

    //CRUD: Delete
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) throws Exception {

        iCourseService.delete(id);

        return ResponseEntity.noContent().build();
    }

}
