package br.com.professorisidro.conta.controller;

import br.com.professorisidro.conta.exception.InvalidAccountException;
import br.com.professorisidro.conta.exception.InvalidBalanceAccountException;
import br.com.professorisidro.conta.exception.InvalidTransferException;
import br.com.professorisidro.events.dto.ErrorDTO;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class TransactionExceptionHandler {
@ExceptionHandler(InvalidAccountException.class)
    public ResponseEntity<ErrorDTO>handleInvalidAccount(InvalidAccountException ex){
    return ResponseEntity.status(404).body(new ErrorDTO(ex.getMessage()));
}

    @ExceptionHandler(InvalidBalanceAccountException.class)
    public ResponseEntity<ErrorDTO>handleInvalidBalance(InvalidBalanceAccountException ex){
        return ResponseEntity.status(400).body(new ErrorDTO(ex.getMessage()));
    }

    @ExceptionHandler(InvalidTransferException.class)
    public ResponseEntity<ErrorDTO>handleInvalidTransfer(InvalidTransferException ex){
        return ResponseEntity.status(400).body(new ErrorDTO(ex.getMessage()));
    }
}
