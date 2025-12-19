package dev.antoniogrillo.corsocinecaeddue.controller;

import dev.antoniogrillo.corsocinecaeddue.model.Recensione;
import dev.antoniogrillo.corsocinecaeddue.service.def.RecensioneService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/recensione")
public class RecensioneController {

    private final RecensioneService service;

    public RecensioneController(RecensioneService service) {
        this.service = service;
    }

    @PostMapping("/add")
    Recensione save(@RequestBody Recensione recensione){
        return service.save(recensione);
    }

    @GetMapping("/find/id/{id}")
    Recensione findById(@PathVariable long id){
        return service.findById(id);
    }

    @PutMapping("/update")
    Recensione update(@RequestBody Recensione recensione) {
        return service.update(recensione);
    }

    @GetMapping("/find/pietanza/{id}")
    List<Recensione> findByPietanzaId(@PathVariable long id){
        return service.findByPietanzaId(id);
    }

    @GetMapping("/find/utente/{id}")
    List<Recensione> findByUtenteId(@PathVariable long id){
        return service.findByUtenteId(id);
    }
}
