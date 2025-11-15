package com.final_task_java.service.interfaces;

import com.final_task_java.model.Inscription;
import com.final_task_java.service.interfaces.generic.ICRUDService;

import java.util.List;
import java.util.Map;

public interface IInscriptionService extends ICRUDService<Inscription, Integer> {

    public Map<String, List<String>> studentByCourse();
}
