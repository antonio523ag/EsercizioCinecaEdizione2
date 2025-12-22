package dev.antoniogrillo.corsocinecaeddue.controller;

import dev.antoniogrillo.corsocinecaeddue.dto.req.LoginRequestDTO;
import dev.antoniogrillo.corsocinecaeddue.dto.req.RegistraUtenteDTO;
import dev.antoniogrillo.corsocinecaeddue.dto.res.LoginResponseDTO;
import dev.antoniogrillo.corsocinecaeddue.dto.res.UtenteResponseDTO;
import dev.antoniogrillo.corsocinecaeddue.service.def.UtenteService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class UtenteController {

    private final UtenteService service;

    public UtenteController(UtenteService service) {
        this.service = service;
    }

    @PostMapping("/all/utente/add")
    ResponseEntity<UtenteResponseDTO> save(@RequestBody RegistraUtenteDTO utente){
        UtenteResponseDTO u =service.save(utente);
        return ResponseEntity.status(201).body(u);
    }

    @PostMapping("/admin/utente/add")
    ResponseEntity<UtenteResponseDTO> registraAdmin(@RequestBody RegistraUtenteDTO utente){
        UtenteResponseDTO u =service.saveAdmin(utente);
        return ResponseEntity.status(201).body(u);
    }

    @PostMapping("/all/utente/login")
    ResponseEntity<UtenteResponseDTO> login(@RequestBody LoginRequestDTO request){
        LoginResponseDTO l= service.login(request);
        return ResponseEntity.status(200).header("Authorization",l.getToken()).body(l.getUtente());
    }

    @GetMapping("/admin/utente/find/all")
    ResponseEntity<List<UtenteResponseDTO>> getAllUtenti(){
        return ResponseEntity.ok(service.findAll());
    }

    @PostMapping("/admin/utente/promuovi/{id}")
    ResponseEntity<UtenteResponseDTO> promuoviAdmin(@PathVariable long id){
        return ResponseEntity.ok(service.promuovi(id));
    }

}
