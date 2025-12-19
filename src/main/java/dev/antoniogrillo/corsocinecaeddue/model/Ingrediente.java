package dev.antoniogrillo.corsocinecaeddue.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

import java.util.List;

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

    public List<Allergene> getAllergeni() {
        return allergeni;
    }

    public void setAllergeni(List<Allergene> allergeni) {
        this.allergeni = allergeni;
    }

    public List<Pietanza> getPietanze() {
        return pietanze;
    }

    public void setPietanze(List<Pietanza> pietanze) {
        this.pietanze = pietanze;
    }
}
