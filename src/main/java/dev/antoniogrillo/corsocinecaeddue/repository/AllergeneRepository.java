package dev.antoniogrillo.corsocinecaeddue.repository;

import dev.antoniogrillo.corsocinecaeddue.model.Allergene;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface AllergeneRepository extends JpaRepository<Allergene, Long> {

    Optional<Allergene> findByNome(String nome);
}
