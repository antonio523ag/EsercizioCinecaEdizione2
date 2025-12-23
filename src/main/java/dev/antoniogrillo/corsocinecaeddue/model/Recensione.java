package dev.antoniogrillo.corsocinecaeddue.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Setter
@Getter
@Entity
@Table(uniqueConstraints = @UniqueConstraint(name="utente_pietanza_unique",columnNames = {"utente_fk", "pietanza_fk"}))
public class Recensione {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    @ManyToOne
    @JoinColumn(name = "utente_fk",nullable = false)
    private Utente recensore;
    @ManyToOne
    @JoinColumn(name = "pietanza_fk",nullable = false)
    private Pietanza pietanza;
    @Column(nullable = false)
    private int voto;
    @Column(nullable = false,updatable = false,insertable = false,columnDefinition = "TIMESTAMP DEFAULT CURRENT_TIMESTAMP")
    @CreationTimestamp
    private LocalDateTime dataCreazione;
    @Version
    private long version;


}
