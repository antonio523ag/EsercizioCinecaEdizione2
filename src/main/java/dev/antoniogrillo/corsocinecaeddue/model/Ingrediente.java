package dev.antoniogrillo.corsocinecaeddue.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Setter
@Getter
@Entity
public class Ingrediente {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    private String nome;
    @ManyToMany
    @JoinTable(name = "Ingredienti_Allergeni",
            joinColumns = @JoinColumn(name = "ingrediente_fk"),
            inverseJoinColumns = @JoinColumn(name="allergene_fk"),
            uniqueConstraints = @UniqueConstraint(name = "ingrediente_allergene_unique",columnNames = {"ingrediente_fk","allergene_fk"}))
    private List<Allergene> allergeni;
    @JsonIgnore
    @ManyToMany
    @JoinTable(name = "Ingredienti_Pietanze",
            joinColumns = @JoinColumn(name = "ingrediente_fk"),
            inverseJoinColumns = @JoinColumn(name="pietanza_fk"),
            uniqueConstraints = @UniqueConstraint(name = "ingrediente_pietanza_unique",columnNames = {"ingrediente_fk","pietanza_fk"}))
    private List<Pietanza> pietanze;

    public Ingrediente() {
    }

}
