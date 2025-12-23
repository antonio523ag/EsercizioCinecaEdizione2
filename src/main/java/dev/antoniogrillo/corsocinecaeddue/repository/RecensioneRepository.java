package dev.antoniogrillo.corsocinecaeddue.repository;

import dev.antoniogrillo.corsocinecaeddue.model.Recensione;
import jakarta.persistence.LockModeType;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

public interface RecensioneRepository extends JpaRepository<Recensione, Long> {
    @Lock(LockModeType.PESSIMISTIC_FORCE_INCREMENT)
    Optional<Recensione> findById(long id);

    Page<Recensione> findAllByPietanza_Id(long id, Pageable pageable);

    @Query("SELECT r FROM Recensione r WHERE r.recensore.id = :id")
    Page<Recensione> findAllByUtenteId(long id, Pageable pageable);
}
