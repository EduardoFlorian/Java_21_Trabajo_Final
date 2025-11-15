package com.final_task_java.service.implement;

import com.final_task_java.model.Inscription;
import com.final_task_java.model.InscriptionDetail;
import com.final_task_java.repository.IInscriptionRepository;
import com.final_task_java.repository.generic.IGenericRepository;
import com.final_task_java.service.implement.generic.CRUDServiceImpl;
import com.final_task_java.service.interfaces.IInscriptionService;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@Service
public class InscriptionServiceImpl extends CRUDServiceImpl<Inscription,Integer> implements IInscriptionService {

    private final IInscriptionRepository iInscriptionRepository;

    public InscriptionServiceImpl(IInscriptionRepository iInscriptionRepository) {
        this.iInscriptionRepository = iInscriptionRepository;
    }

    @Override
    public IGenericRepository getRepository() {
        return iInscriptionRepository;
    }

    @Override
    public Map<String, List<String>> studentByCourse() {

        //Obtiene en un stream el listado de detalles por cada inscripcion
        Stream<List<InscriptionDetail>> listStreamInscriptionDetail = iInscriptionRepository.findAll().stream().map(e->e.getInscriptionDetails());

        //Aqui con flatMap() tomamos cada listado de detalles y lo convierte en un elemento individual dentro del stream.
        //Antes del flatMap [ [A, B], [C] ]
        //Despues del flatMap [A, B, C]
        Stream<InscriptionDetail> streamInscriptionDetail = listStreamInscriptionDetail.flatMap(Collection::stream);

        //Agrupamos por nombre de curso y el segundo valor es un listado de los estudiantes inscritos
        Map<String, List<String>> byCourse = streamInscriptionDetail
                .collect(Collectors.groupingBy(
                        d -> d.getCourse().getName(), Collectors.mapping(d->d.getInscription().getStudent().getFullName(),Collectors.toList())
                ));
        return byCourse;
    }
}
