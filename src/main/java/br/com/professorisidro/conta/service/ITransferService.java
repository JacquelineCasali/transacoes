package br.com.professorisidro.conta.service;

import br.com.professorisidro.conta.dto.TransferDTO;
import br.com.professorisidro.conta.model.Transaction;

public interface ITransferService {
    public Transaction transferValues(TransferDTO transferDTO);
}
