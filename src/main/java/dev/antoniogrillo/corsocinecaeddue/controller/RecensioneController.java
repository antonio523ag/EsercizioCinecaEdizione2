package dev.antoniogrillo.corsocinecaeddue.controller;

import dev.antoniogrillo.corsocinecaeddue.dto.req.AggiungiRecensioneDTO;
import dev.antoniogrillo.corsocinecaeddue.dto.req.ModificaRecensioneDTO;
import dev.antoniogrillo.corsocinecaeddue.dto.res.RecensioneReponseDTO;
import dev.antoniogrillo.corsocinecaeddue.model.Utente;
import dev.antoniogrillo.corsocinecaeddue.service.def.RecensioneService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class RecensioneController {

    private final RecensioneService service;

    public RecensioneController(RecensioneService service) {
        this.service = service;
    }

    @PostMapping("/user/recensione/add")
    ResponseEntity<RecensioneReponseDTO> save(@RequestBody AggiungiRecensioneDTO recensione, UsernamePasswordAuthenticationToken upat){
        Utente u= (Utente) upat.getPrincipal();
        return ResponseEntity.ok(service.save(recensione,u));
    }

    @GetMapping("/all/recensione/find/id/{id}")
    ResponseEntity<RecensioneReponseDTO> findById(@PathVariable long id){
        return ResponseEntity.ok( service.findById(id));
    }

    @PutMapping("/user/recensione/update")
    ResponseEntity<RecensioneReponseDTO> update(@RequestBody ModificaRecensioneDTO recensione,UsernamePasswordAuthenticationToken upat) {
        Utente u= (Utente) upat.getPrincipal();
        if(u==null)return ResponseEntity.status(HttpStatus.FORBIDDEN).build();
        return ResponseEntity.ok( service.update(recensione,u.getId()));
    }

    @GetMapping("/all/recensione/find/pietanza/{id}")
    ResponseEntity<List<RecensioneReponseDTO>> findByPietanzaId(@PathVariable long id){
        return ResponseEntity.ok( service.findByPietanzaId(id));
    }

    @GetMapping("/all/recensione/find/utente/{id}")
    ResponseEntity<List<RecensioneReponseDTO>> findByUtenteId(@PathVariable long id){
        return ResponseEntity.ok( service.findByUtenteId(id));
    }
}
