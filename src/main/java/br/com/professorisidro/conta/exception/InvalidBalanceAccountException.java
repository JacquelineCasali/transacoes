package br.com.professorisidro.conta.exception;

public class InvalidBalanceAccountException extends RuntimeException {

    public InvalidBalanceAccountException(String msg){
        super(msg);
    }

}
