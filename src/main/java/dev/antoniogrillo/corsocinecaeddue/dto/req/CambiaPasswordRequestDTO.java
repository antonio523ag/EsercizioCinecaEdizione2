package dev.antoniogrillo.corsocinecaeddue.dto.req;

import lombok.Data;

@Data
public class CambiaPasswordRequestDTO {
    private String password;
    private String confermaPassword;
    private String vecchiaPassword;
}
