package dev.antoniogrillo.corsocinecaeddue.repository;

import dev.antoniogrillo.corsocinecaeddue.model.Recensione;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface RecensioneRepository extends JpaRepository<Recensione, Long> {

    List<Recensione> findAllByPietanza_Id(long id);

    @Query("SELECT r FROM Recensione r WHERE r.recensore.id = :id")
    List<Recensione> findAllByUtenteId(long id);
}
