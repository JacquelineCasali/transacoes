package br.com.professorisidro.conta.exception;

public class InvalidAccountException extends RuntimeException {

    public InvalidAccountException(String msg){
        super(msg);
    }

}
