package com.final_task_java.service.implement;

import com.final_task_java.model.Student;
import com.final_task_java.repository.IStudentRepository;
import com.final_task_java.repository.generic.IGenericRepository;
import com.final_task_java.service.implement.generic.CRUDServiceImpl;
import com.final_task_java.service.interfaces.IStudentService;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;

@Service
public class StudentServiceImpl extends CRUDServiceImpl<Student, Integer> implements IStudentService{

    private final IStudentRepository iStudentRepository;

    public StudentServiceImpl(IStudentRepository iStudentRepository) {
        this.iStudentRepository = iStudentRepository;
    }

    @Override
    public IGenericRepository<Student, Integer> getRepository() {
        return iStudentRepository;
    }

    //Metodo que ordena por edad de forma descendente a los estudiantes usando progra funcional
    @Override
    public List<Student> findAllOrderDesc() {

        List <Student> orderList = iStudentRepository.findAll().stream()
                .sorted(Comparator.comparingInt(Student::getAge).reversed()).toList();

        return orderList;
    }
}
