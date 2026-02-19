package br.com.professorisidro.conta.model;

import br.com.professorisidro.conta.exception.InvalidBalanceAccountException;
import jakarta.persistence.*;

@Entity
@Table(name="tbl_account")
public class Conta {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "accont_number")
    private Integer number;

    //balande= saldo
    @Column(name = "balance")
    private Double  balance;

    public Integer getNumber() {
        return number;
    }

    public void setNumber(Integer number) {
        this.number = number;
    }

    public Double getBalance() {
        return balance;
    }

    public void setBalance(Double balance) {
       if(balance<0){
           throw new InvalidBalanceAccountException("Account #"+this.number+" - balance cannot be negative");
       }

        this.balance = balance;
    }
}
