package com.myproject.springsecurity.config;

import org.modelmapper.ModelMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ModelMapperConfig {

    // Creating the ModelMapper bean explicitly
    @Bean
    public ModelMapper modelMapper() {
        return new ModelMapper();
    }

}
