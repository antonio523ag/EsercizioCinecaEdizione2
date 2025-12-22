package dev.antoniogrillo.corsocinecaeddue.dto.req;

import java.time.LocalDate;

public class RegistraUtenteDTO {

    private String nome;
    private String cognome;
    private String username;
    private LocalDate dataDiNascita;
    private String password;
    private String passwordRipetuta;

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCognome() {
        return cognome;
    }

    public void setCognome(String cognome) {
        this.cognome = cognome;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public LocalDate getDataDiNascita() {
        return dataDiNascita;
    }

    public void setDataDiNascita(LocalDate dataDiNascita) {
        this.dataDiNascita = dataDiNascita;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getPasswordRipetuta() {
        return passwordRipetuta;
    }

    public void setPasswordRipetuta(String passwordRipetuta) {
        this.passwordRipetuta = passwordRipetuta;
    }
}
