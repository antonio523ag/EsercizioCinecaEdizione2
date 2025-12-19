package dev.antoniogrillo.corsocinecaeddue.controller;

import dev.antoniogrillo.corsocinecaeddue.model.Utente;
import dev.antoniogrillo.corsocinecaeddue.service.def.UtenteService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/utente")
public class UtenteController {

    private final UtenteService service;

    public UtenteController(UtenteService service) {
        this.service = service;
    }

    @PostMapping("/add")
    Utente save(@RequestBody Utente utente){
        return service.save(utente);
    }

    @PostMapping("/login")
    Utente login(@RequestParam String username,@RequestParam String password){
        return service.login(username, password);
    }

}
