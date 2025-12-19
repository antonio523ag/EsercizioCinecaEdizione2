package dev.antoniogrillo.corsocinecaeddue.controller;

import dev.antoniogrillo.corsocinecaeddue.model.Allergene;
import dev.antoniogrillo.corsocinecaeddue.service.def.AllergeneService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/allergene")
public class AllergeneController {

    private final AllergeneService service;

    public AllergeneController(AllergeneService service) {
        this.service = service;
    }

    @GetMapping("/find/id/{id}")
    Allergene findById(@PathVariable long id){
        return service.findById(id);
    }

    @PostMapping("/add")
    Allergene save(@RequestParam String allergene){
        return service.save(allergene);
    }

    @DeleteMapping("/delete/{id}")
    void deleteById(@PathVariable long id){
        service.deleteById(id);
    }

    @GetMapping("/find/all")
    List<Allergene> findAll(){
        return service.findAll();
    }

    @GetMapping("/find/nome")
    Allergene findByNome(@RequestParam String nome){
        return service.findByNome(nome);
    }

}
