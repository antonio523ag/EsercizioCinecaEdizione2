package dev.antoniogrillo.corsocinecaeddue.repository;

import dev.antoniogrillo.corsocinecaeddue.model.Ingrediente;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IngredienteRepository extends JpaRepository<Ingrediente, Long> {
}
