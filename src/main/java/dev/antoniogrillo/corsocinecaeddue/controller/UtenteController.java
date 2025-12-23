package dev.antoniogrillo.corsocinecaeddue.controller;

import dev.antoniogrillo.corsocinecaeddue.dto.req.CambiaPasswordRequestDTO;
import dev.antoniogrillo.corsocinecaeddue.dto.req.LoginRequestDTO;
import dev.antoniogrillo.corsocinecaeddue.dto.req.RegistraUtenteDTO;
import dev.antoniogrillo.corsocinecaeddue.dto.res.LoginResponseDTO;
import dev.antoniogrillo.corsocinecaeddue.dto.res.UtenteResponseDTO;
import dev.antoniogrillo.corsocinecaeddue.model.Utente;
import dev.antoniogrillo.corsocinecaeddue.service.def.UtenteService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class UtenteController {

    private final UtenteService service;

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

    @PutMapping("/authorized/utente/password/update")
    ResponseEntity<Void> cambiaPassword(@RequestBody CambiaPasswordRequestDTO request, @AuthenticationPrincipal UserDetails userDetails){
        Utente u=(Utente) userDetails;
        service.cambiaPassword(request,u.getId());
        return ResponseEntity.ok().build();
    }



}
