package dev.antoniogrillo.corsocinecaeddue.service.def;

import dev.antoniogrillo.corsocinecaeddue.model.Ingrediente;

import java.util.List;

public interface IngredienteService {
    Ingrediente save(Ingrediente ingrediente);
    Ingrediente findById(long id);
    void deleteById(long id);
    List<Ingrediente> findAll();
    Ingrediente findByNome(String nome);
}
