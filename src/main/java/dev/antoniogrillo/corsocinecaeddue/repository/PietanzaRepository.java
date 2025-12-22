package dev.antoniogrillo.corsocinecaeddue.repository;

import dev.antoniogrillo.corsocinecaeddue.model.Pietanza;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface PietanzaRepository extends JpaRepository<Pietanza, Long> {
    Optional<Pietanza> findByNome(String nome);
}
