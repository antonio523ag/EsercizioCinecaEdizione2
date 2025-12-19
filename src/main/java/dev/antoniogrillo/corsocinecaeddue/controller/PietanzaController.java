package dev.antoniogrillo.corsocinecaeddue.controller;

import dev.antoniogrillo.corsocinecaeddue.model.Pietanza;
import dev.antoniogrillo.corsocinecaeddue.service.def.PietanzaService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/pietanza")
public class PietanzaController {

    private final PietanzaService service;

    public PietanzaController(PietanzaService service) {
        this.service = service;
    }

    @PostMapping("/add")
    Pietanza save(@RequestBody Pietanza pietanza) {
        return service.save(pietanza);
    }

    @GetMapping("/find/id/{id}")
    Pietanza findById(@PathVariable long id){
        return service.findById(id);
    }

    @DeleteMapping("/delete/{id}")
    void deleteById(@PathVariable long id){
        service.deleteById(id);
    }

    @GetMapping("/find/all")
    List<Pietanza> findAll(){
        return service.findAll();
    }

    @GetMapping("/find/nome")
    Pietanza findByNome(@RequestParam String nome){
        return service.findByNome(nome);
    }
}
