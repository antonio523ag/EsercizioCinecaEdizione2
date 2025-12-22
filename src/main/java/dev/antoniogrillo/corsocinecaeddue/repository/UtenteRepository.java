package dev.antoniogrillo.corsocinecaeddue.repository;

import dev.antoniogrillo.corsocinecaeddue.model.Utente;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UtenteRepository extends JpaRepository<Utente, Long> {
    Optional<Utente> findByEmail(String email);
    Optional<Utente> findByEmailAndPassword(String email, String password);
}
