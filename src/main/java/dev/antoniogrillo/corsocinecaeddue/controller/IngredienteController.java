package dev.antoniogrillo.corsocinecaeddue.controller;

import dev.antoniogrillo.corsocinecaeddue.model.Ingrediente;
import dev.antoniogrillo.corsocinecaeddue.service.def.IngredienteService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/ingrediente")
public class IngredienteController {

    private final IngredienteService service;

    public IngredienteController(IngredienteService service) {
        this.service = service;
    }

    @PostMapping("/add")
    Ingrediente save(@RequestBody Ingrediente ingrediente){
        return service.save(ingrediente);
    }

    @GetMapping("/find/id/{id}")
    Ingrediente findById(@PathVariable long id){
        return service.findById(id);
    }

    @DeleteMapping("/delete/{id}")
    void deleteById(long id){
        service.deleteById(id);
    }

    @GetMapping("/find/all")
    List<Ingrediente> findAll(){
        return service.findAll();
    }

    @GetMapping("/find/nome")
    Ingrediente findByNome(@RequestParam String nome){
        return service.findByNome(nome);
    }
}
