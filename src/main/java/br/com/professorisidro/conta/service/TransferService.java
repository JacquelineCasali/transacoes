package br.com.professorisidro.conta.service;

import br.com.professorisidro.conta.dto.TransferDTO;
import br.com.professorisidro.conta.exception.InvalidAccountException;
import br.com.professorisidro.conta.model.Conta;
import br.com.professorisidro.conta.model.Transaction;
import br.com.professorisidro.conta.repository.ContaRepository;
import br.com.professorisidro.conta.repository.TransactionRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class TransferService implements ITransferService{

    private ContaRepository contaRepository;
    private TransactionRepository transactionRepository;

    public TransferService(ContaRepository contaRepository, TransactionRepository transactionRepository) {
        this.contaRepository = contaRepository;
        this.transactionRepository = transactionRepository;
    }


    @Override
    // executa por completo ou não executa
    @Transactional
    public Transaction transferValues(TransferDTO transferDTO) {
        Conta src =contaRepository.findById(transferDTO.debitAccountNumber())
                .orElseThrow(() -> new InvalidAccountException("Account #"+transferDTO.debitAccountNumber()+" does not exists"));

        Conta destino =contaRepository.findById(transferDTO.creditAccountNumber())
                .orElseThrow(() -> new InvalidAccountException("Account #"+transferDTO.creditAccountNumber()+" does not exists"));
        //conta destino
        destino.setBalance(destino.getBalance()+transferDTO.amount());
        contaRepository.save(destino);
        System.out.println("Conta:"+ destino.getNumber()+ " New Balance $ " + destino.getBalance());
        //conta origem
        src.setBalance(src.getBalance() - transferDTO.amount());
        contaRepository.save(src);
        System.out.println("Conta:"+ src.getNumber()+ " New Balance $ " + src.getBalance());

        // transação
        Transaction transaction =new Transaction();
        transaction.setDebitAccount(src);
        transaction.setCreditAccount(destino);
        transaction.setAmount(transferDTO.amount());
        transaction.setTimestamp(LocalDateTime.now());

        return transactionRepository.save(transaction);
    }
}
