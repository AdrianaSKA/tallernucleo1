package com.proyecto.service;

import com.proyecto.model.Videogame;
import com.proyecto.repository.VideogameRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class VideogameService {
    @Autowired
    VideogameRepository videogameRepository;

    public Videogame saveVideogame(Videogame videogame){
        return this.videogameRepository.save(videogame);
    }

    public List<Videogame> getAllVideogames(){
        return this.videogameRepository.findAll();
    }

    public Optional<Videogame> getVideogameById(Long id){
        return this.videogameRepository.findById(id);
    }

    public void deleteVideogame(Long id){
        this.videogameRepository.deleteById(id);
    }
}
