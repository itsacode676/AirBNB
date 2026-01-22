package com.AirBnb.AirBnbClone.configs;


import org.modelmapper.ModelMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ModelConfigs {
    @Bean
    public ModelMapper getModelMapper(){return new ModelMapper(); }
}
