package dev.antoniogrillo.corsocinecaeddue.controller;

import dev.antoniogrillo.corsocinecaeddue.dto.req.AggiungiRecensioneDTO;
import dev.antoniogrillo.corsocinecaeddue.dto.req.ModificaRecensioneDTO;
import dev.antoniogrillo.corsocinecaeddue.dto.res.PaginaRecensioneResponseDTO;
import dev.antoniogrillo.corsocinecaeddue.dto.res.RecensioneReponseDTO;
import dev.antoniogrillo.corsocinecaeddue.model.Utente;
import dev.antoniogrillo.corsocinecaeddue.service.def.RecensioneService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
public class RecensioneController {

    private final RecensioneService service;


    @PostMapping("/user/recensione/add")
    ResponseEntity<RecensioneReponseDTO> save(@RequestBody AggiungiRecensioneDTO recensione, @AuthenticationPrincipal UserDetails upat){
        Utente u= (Utente) upat;
        return ResponseEntity.ok(service.save(recensione,u));
    }

    @GetMapping("/all/recensione/find/id/{id}")
    ResponseEntity<RecensioneReponseDTO> findById(@PathVariable long id){
        return ResponseEntity.ok( service.findById(id));
    }

    @PutMapping("/user/recensione/update")
    ResponseEntity<RecensioneReponseDTO> update(@RequestBody ModificaRecensioneDTO recensione, @AuthenticationPrincipal UserDetails upat) {
        Utente u= (Utente) upat;
        if(u==null)return ResponseEntity.status(HttpStatus.FORBIDDEN).build();
        return ResponseEntity.ok( service.update(recensione,u.getId()));
    }

    @GetMapping("/all/recensione/find/pietanza/{id}/{numeroPagina}")
    ResponseEntity<PaginaRecensioneResponseDTO> findByPietanzaId(@PathVariable long id,@PathVariable int numeroPagina){
        return ResponseEntity.ok( service.findByPietanzaId(id,numeroPagina));
    }

    @GetMapping("/all/recensione/find/utente/{id}/{numeroPagina}")
    ResponseEntity<PaginaRecensioneResponseDTO> findByUtenteId(@PathVariable long id, @PathVariable int numeroPagina){
        return ResponseEntity.ok( service.findByUtenteId(id,numeroPagina));
    }

    @GetMapping("/all/recensione/find/pietanza/{id}")
    ResponseEntity<PaginaRecensioneResponseDTO> findByPietanzaId(@PathVariable long id){
        return ResponseEntity.ok( service.findByPietanzaId(id,0));
    }

    @GetMapping("/all/recensione/find/utente/{id}")
    ResponseEntity<PaginaRecensioneResponseDTO> findByUtenteId(@PathVariable long id){
        return ResponseEntity.ok( service.findByUtenteId(id,0));
    }
}
