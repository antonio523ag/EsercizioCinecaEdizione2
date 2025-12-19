package dev.antoniogrillo.corsocinecaeddue.model;

import jakarta.persistence.*;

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
    public Recensione() {
    }
    public long getId() {
        return id;
    }
    public void setId(long id) {
        this.id = id;
    }
    public Utente getRecensore() {
        return recensore;
    }
    public void setRecensore(Utente recensore) {
        this.recensore = recensore;
    }
    public Pietanza getPietanza() {
        return pietanza;
    }
    public void setPietanza(Pietanza pietanza) {
        this.pietanza = pietanza;
    }
    public int getVoto() {
        return voto;
    }
    public void setVoto(int voto) {
        this.voto = voto;
    }



}
