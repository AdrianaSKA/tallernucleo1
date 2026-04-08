package com.proyecto.service;

import com.proyecto.model.Consola;
import com.proyecto.repository.ConsolaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ConsolaService {

    @Autowired
    ConsolaRepository consolaRepository;

    public List<Consola> getAll(){
        return consolaRepository.findAll();
    }
}
