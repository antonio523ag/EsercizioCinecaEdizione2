package dev.antoniogrillo.corsocinecaeddue.dto.res;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Setter
@Getter
public class MessageErrorDTO {
    private String message;
    private LocalDateTime dataOraChiamata;

}
