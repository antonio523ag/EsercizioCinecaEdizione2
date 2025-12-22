package dev.antoniogrillo.corsocinecaeddue.controller;

import dev.antoniogrillo.corsocinecaeddue.dto.res.AllergeneResponseDTO;
import dev.antoniogrillo.corsocinecaeddue.service.def.AllergeneService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class AllergeneController {

    private final AllergeneService service;

    public AllergeneController(AllergeneService service) {
        this.service = service;
    }

    @GetMapping("/authorized/allerene/find/id/{id}")
    ResponseEntity<AllergeneResponseDTO> findById(@PathVariable long id){
        return ResponseEntity.ok(service.findById(id));
    }

    @PostMapping("/admin/allergene/add")
    ResponseEntity<AllergeneResponseDTO> save(@RequestParam String allergene){
        return ResponseEntity.ok( service.save(allergene));
    }

    @DeleteMapping("/admin/allergene/delete/{id}")
    ResponseEntity<Void> deleteById(@PathVariable long id){
        service.deleteById(id);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/authorized/allergene/find/all")
    ResponseEntity<List<AllergeneResponseDTO>> findAll(){
        return ResponseEntity.ok(service.findAll());
    }

    @GetMapping("/authorized/allergene/find/nome")
    ResponseEntity<AllergeneResponseDTO> findByNome(@RequestParam String nome){
        return ResponseEntity.ok(service.findByNome(nome));
    }

}
