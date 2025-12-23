package dev.antoniogrillo.corsocinecaeddue.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Setter
@Getter
@Entity
public class Pietanza {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    private String nome;
    @ManyToMany(mappedBy = "pietanze")
    private List<Ingrediente> ingredienti;
    @JsonIgnore
    @OneToMany(mappedBy = "pietanza")
    private List<Recensione> recensioni;

    public Pietanza() {
    }


}
