package dev.antoniogrillo.corsocinecaeddue.controller;

import dev.antoniogrillo.corsocinecaeddue.dto.req.AggiungiPietanzaDTO;
import dev.antoniogrillo.corsocinecaeddue.dto.res.PietanzaResponseDTO;
import dev.antoniogrillo.corsocinecaeddue.service.def.PietanzaService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class PietanzaController {

    private final PietanzaService service;

    public PietanzaController(PietanzaService service) {
        this.service = service;
    }

    @PostMapping("/authenticated/pietanza/add")
    ResponseEntity<PietanzaResponseDTO> save(@RequestBody AggiungiPietanzaDTO pietanza) {
        return ResponseEntity.ok(service.save(pietanza));
    }

    @GetMapping("/all/pietanza/find/id/{id}")
    ResponseEntity<PietanzaResponseDTO> findById(@PathVariable long id){
        return ResponseEntity.ok( service.findById(id));
    }

    @DeleteMapping("/admin/pietanza/delete/{id}")
    ResponseEntity<Void> deleteById(@PathVariable long id){
        service.deleteById(id);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/all/pietanza/find/all")
    ResponseEntity<List<PietanzaResponseDTO>> findAll(){
        return ResponseEntity.ok(service.findAll());
    }

    @GetMapping("/all/pietanza/find/nome")
    ResponseEntity<PietanzaResponseDTO> findByNome(@RequestParam String nome){
        return ResponseEntity.ok( service.findByNome(nome));
    }
}
