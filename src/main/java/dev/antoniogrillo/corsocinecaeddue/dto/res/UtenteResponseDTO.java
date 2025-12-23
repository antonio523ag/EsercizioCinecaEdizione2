package dev.antoniogrillo.corsocinecaeddue.dto.res;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Setter
@Getter
public class UtenteResponseDTO {

    private long id;
    private String nome;
    private String cognome;
    private String username;
    private String ruolo;
    private LocalDate dataDiNascita;

}
