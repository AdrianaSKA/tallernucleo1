package com.proyecto.service;

import com.proyecto.model.Genero;
import com.proyecto.repository.GeneroRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GeneroService {

    @Autowired
    GeneroRepository generoRepository;

    public List<Genero> getAll(){
        return generoRepository.findAll();
    }
}