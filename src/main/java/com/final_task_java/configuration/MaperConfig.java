package com.final_task_java.configuration;

import org.modelmapper.ModelMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class MaperConfig {

    //Bean que nos ayudara a gestionar las clases DTO cuando no se tenga discrepancia en el mapeod de los argumentos de la Entidad y el DTO
    @Bean("defaultMapper")
    public ModelMapper defaultMapper(){
        return new ModelMapper();
    }
}
