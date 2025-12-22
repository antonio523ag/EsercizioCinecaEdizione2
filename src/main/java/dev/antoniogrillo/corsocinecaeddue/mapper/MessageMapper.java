package dev.antoniogrillo.corsocinecaeddue.mapper;

import dev.antoniogrillo.corsocinecaeddue.dto.res.MessageErrorDTO;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
public class MessageMapper {

    public MessageErrorDTO toMessageErrorDTO(Exception e){
        MessageErrorDTO messageErrorDTO = new MessageErrorDTO();
        messageErrorDTO.setMessage(e.getMessage());
        messageErrorDTO.setDataOraChiamata(LocalDateTime.now());
        return messageErrorDTO;
    }
}
