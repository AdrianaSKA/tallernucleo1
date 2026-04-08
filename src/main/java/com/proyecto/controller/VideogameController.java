package com.proyecto.controller;

import com.proyecto.model.Videogame;
import com.proyecto.service.ConsolaService;
import com.proyecto.service.GeneroService;
import com.proyecto.service.VideogameService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.stream.Collectors;

@Controller
public class VideogameController {
    @Autowired
    GeneroService generoService;

    @Autowired
    ConsolaService consolaService;

    @Autowired
    VideogameService videogameService;


    @GetMapping("/")
    public String home(Model model, Authentication authentication){

        String role = authentication.getAuthorities().stream()
                .map(GrantedAuthority::getAuthority)
                .filter(auth -> auth.startsWith("ROLE_"))
                .collect(Collectors.joining(","));

        model.addAttribute("role", role);
        model.addAttribute("videogames", videogameService.getAllVideogames());
        return "videogame/home";
    }

    @GetMapping("/add-videogame")
    public String getFormVideogame(Model model){
        model.addAttribute("videogame", new Videogame());
        model.addAttribute("generos", generoService.getAll());
        model.addAttribute("consolas", consolaService.getAll());
        return "videogame/add-videogame";
    }

    @PostMapping("/add-videogame")
    public String addVideogame(@ModelAttribute Videogame videogame){
        videogameService.saveVideogame(videogame);
        return "redirect:/";
    }

    @GetMapping("/videogame/edit/{id}")
    public String getFormVideogameEdit(@PathVariable Long id, Model model){
        Videogame videogame = videogameService.getVideogameById(id).orElseThrow();
        model.addAttribute("videogame", videogame);
        model.addAttribute("generos", generoService.getAll());
        model.addAttribute("consolas", consolaService.getAll());
        return "videogame/add-videogame";
    }

    @PostMapping("/videogame/edit/{id}")
    public String editVideogame(@PathVariable Long id, @ModelAttribute Videogame videogame){
        videogame.setId(id);
        videogameService.saveVideogame(videogame);
        return "redirect:/";
    }

    @PostMapping("/videogame/delete/{id}")
    public String deleteVideogame(@PathVariable Long id){
        videogameService.deleteVideogame(id);
        return "redirect:/";
    }
}
