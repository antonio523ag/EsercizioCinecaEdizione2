package dev.antoniogrillo.corsocinecaeddue.controller;

import dev.antoniogrillo.corsocinecaeddue.dto.req.AggiungiIngredienteDTO;
import dev.antoniogrillo.corsocinecaeddue.dto.res.IngredienteResponseDTO;
import dev.antoniogrillo.corsocinecaeddue.service.def.IngredienteService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class IngredienteController {

    private final IngredienteService service;

    public IngredienteController(IngredienteService service) {
        this.service = service;
    }

    @PostMapping("(/authorized/ingrediente/add")
    ResponseEntity<IngredienteResponseDTO> save(@RequestBody AggiungiIngredienteDTO ingrediente){
        return ResponseEntity.ok(service.save(ingrediente));
    }

    @GetMapping("/authorized/ingrediente/find/id/{id}")
    ResponseEntity<IngredienteResponseDTO> findById(@PathVariable long id){
        return ResponseEntity.ok( service.findById(id));
    }

    @DeleteMapping("/admin/ingrediente/delete/{id}")
    ResponseEntity<Void> deleteById(long id){
        service.deleteById(id);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/authorized/ingrediente/find/all")
    ResponseEntity<List<IngredienteResponseDTO>> findAll(){
        return ResponseEntity.ok( service.findAll());
    }

    @GetMapping("/authorized/ingrediente/find/nome")
    ResponseEntity<IngredienteResponseDTO> findByNome(@RequestParam String nome){
        return ResponseEntity.ok( service.findByNome(nome));
    }
}
