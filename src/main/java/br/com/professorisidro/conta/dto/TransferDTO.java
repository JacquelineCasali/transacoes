package br.com.professorisidro.conta.dto;

public record TransferDTO(Integer debitAccountNumber, Integer creditAccountNumber, Double amount) {
}
