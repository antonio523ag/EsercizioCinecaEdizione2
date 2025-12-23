package dev.antoniogrillo.corsocinecaeddue.exception;

import dev.antoniogrillo.corsocinecaeddue.dto.res.MessageErrorDTO;
import dev.antoniogrillo.corsocinecaeddue.mapper.MessageMapper;
import lombok.RequiredArgsConstructor;
import org.hibernate.PessimisticLockException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.orm.ObjectOptimisticLockingFailureException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.sql.SQLIntegrityConstraintViolationException;

@RestControllerAdvice
@RequiredArgsConstructor
public class CustomRestControllerAdvice {

    private final MessageMapper messageMapper;


    @ExceptionHandler(SQLIntegrityConstraintViolationException.class)
    public ResponseEntity<MessageErrorDTO> sqlIntegrityConstraintViolationExceptionHandler(
            SQLIntegrityConstraintViolationException e){
        MessageErrorDTO messageErrorDTO = messageMapper.toMessageErrorDTO(e);
        return new ResponseEntity<>(messageErrorDTO, HttpStatus.CONFLICT);
    }

    @ExceptionHandler(PessimisticLockException.class)
    public ResponseEntity<MessageErrorDTO> pessimisticLockExceptionHandler(
            PessimisticLockException e){
        MessageErrorDTO messageErrorDTO = messageMapper.toMessageErrorDTO(e);
        return new ResponseEntity<>(messageErrorDTO, HttpStatus.CONFLICT);
    }

    @ExceptionHandler(ObjectOptimisticLockingFailureException.class)
    public ResponseEntity<MessageErrorDTO> objectOptimisticLockingFailureExceptionHandler(
            ObjectOptimisticLockingFailureException e){
        MessageErrorDTO messageErrorDTO = messageMapper.toMessageErrorDTO(e);
        return new ResponseEntity<>(messageErrorDTO, HttpStatus.CONFLICT);
    }
}
