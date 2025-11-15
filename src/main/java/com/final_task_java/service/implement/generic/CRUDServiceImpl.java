package com.final_task_java.service.implement.generic;

import com.final_task_java.exception.IdNotFoundException;
import com.final_task_java.repository.generic.IGenericRepository;
import com.final_task_java.service.interfaces.generic.ICRUDService;

import java.lang.reflect.Method;
import java.util.List;

public abstract class CRUDServiceImpl<T,ID> implements ICRUDService<T,ID> {

    public abstract IGenericRepository<T,ID> getRepository ();

    @Override
    public T save(T t) throws Exception {
        return getRepository().save(t);
    }

    @Override
    public T update(ID id, T t) throws Exception {

        //Validar ID usando Java Reflection
        //Obtenemos la clase en tiempo de ejecución con Java Reflection
        String className = t.getClass().getSimpleName();
        System.out.println(className);

        //Recreamos su metodo set con Java Reflection
        String methodName = "setId" + className; //Ejem: setIdStudent

        //Metodo definido (pasamos como parametro el nombre del metodo y el tipo de dato que recibira)
        Method setIdMethod = t.getClass().getMethod(methodName, id.getClass());

        //Invocamos metodo
        setIdMethod.invoke(t,id);

        //Basicamente estamos seteando el valor del id al momento de que el save() reciba el objeto a guardar, ya que si lo enviamos en nulo, creara un objeto nuevo y lo que queremos nosotros es actualizar, no crear

        getRepository().findById(id).orElseThrow(()-> new IdNotFoundException("ID NOT FOUND: " + id));
        return getRepository().save(t);
    }

    @Override
    public List<T> findAll() throws Exception {
        return getRepository().findAll();
    }

    @Override
    public T findById(ID id) throws Exception {
        return getRepository().findById(id).orElseThrow(()-> new IdNotFoundException("ID NOT FOUND: " + id));
    }

    @Override
    public void delete(ID id) throws Exception {
        getRepository().findById(id).orElseThrow(()-> new IdNotFoundException("ID NOT FOUND: " + id));
        getRepository().deleteById(id);
    }
}
