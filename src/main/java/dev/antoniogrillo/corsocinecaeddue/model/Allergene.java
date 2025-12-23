package dev.antoniogrillo.corsocinecaeddue.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Entity
@Getter
@Setter
public class Allergene {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    @Column(nullable = false,unique = true)
    private String nome;
    @JsonIgnore
    @ManyToMany(mappedBy = "allergeni")
    private List<Ingrediente> ingredienti;
}
