package dev.antoniogrillo.corsocinecaeddue.dto.req;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Setter
@Getter
public class RegistraUtenteDTO {

    private String nome;
    private String cognome;
    private String username;
    private LocalDate dataDiNascita;
    private String password;
    private String passwordRipetuta;

}
