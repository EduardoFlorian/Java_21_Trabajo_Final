package com.final_task_java.service.implement;

import com.final_task_java.model.Course;
import com.final_task_java.repository.ICourseRepository;
import com.final_task_java.repository.generic.IGenericRepository;
import com.final_task_java.service.implement.generic.CRUDServiceImpl;
import com.final_task_java.service.interfaces.ICourseService;
import org.springframework.stereotype.Service;

@Service
public class CourseServiceImpl extends CRUDServiceImpl<Course,Integer> implements ICourseService {

    private final ICourseRepository iCourseRepository;

    public CourseServiceImpl(ICourseRepository iCourseRepository) {
        this.iCourseRepository = iCourseRepository;
    }

    @Override
    public IGenericRepository<Course, Integer> getRepository() {
        return iCourseRepository;
    }
}
