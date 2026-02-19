package br.com.professorisidro.conta.model;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "tbl_transaction")
public class Transaction {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "transaction_number")
    private Integer number;
    // hora que a transação aconteceu
    @Column(name = "timestamp")
    private LocalDateTime timestamp;

   //valor da transação
    @Column(name = "amount")
    private Double amount;
    //conta de debito
    @ManyToOne
    @JoinColumn(name = "debit_account_number")
    private Conta debitAccount;
//conta de credito
    @ManyToOne
    @JoinColumn(name = "credit_account_number")
    private Conta creditAccount;

    public Integer getNumber() {
        return number;
    }

    public void setNumber(Integer number) {
        this.number = number;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }

    public Double getAmount() {
        return amount;
    }

    public void setAmount(Double amount) {
        this.amount = amount;
    }

    public Conta getDebitAccount() {
        return debitAccount;
    }

    public void setDebitAccount(Conta debitAccount) {
        this.debitAccount = debitAccount;
    }

    public Conta getCreditAccount() {
        return creditAccount;
    }

    public void setCreditAccount(Conta creditAccount) {
        this.creditAccount = creditAccount;
    }

}