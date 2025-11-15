package com.final_task_java.service.interfaces;

import com.final_task_java.model.Student;
import com.final_task_java.service.interfaces.generic.ICRUDService;
import org.springframework.stereotype.Service;

import java.util.List;


public interface IStudentService extends ICRUDService<Student,Integer> {

    public List<Student> findAllOrderDesc();

}
