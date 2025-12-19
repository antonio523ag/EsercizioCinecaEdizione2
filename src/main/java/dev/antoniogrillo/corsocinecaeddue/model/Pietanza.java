package dev.antoniogrillo.corsocinecaeddue.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

import java.util.List;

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
    public long getId() {
        return id;
    }
    public void setId(long id) {
        this.id = id;
    }
    public String getNome() {
        return nome;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }
    public List<Ingrediente> getIngredienti() {
        return ingredienti;
    }
    public void setIngredienti(List<Ingrediente> ingredienti) {
        this.ingredienti = ingredienti;
    }

    public List<Recensione> getRecensioni() {
        return recensioni;
    }
    public void setRecensioni(List<Recensione> recensioni) {
        this.recensioni = recensioni;
    }


}
