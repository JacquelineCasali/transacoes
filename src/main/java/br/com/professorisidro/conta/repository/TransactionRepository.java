package br.com.professorisidro.conta.repository;


import br.com.professorisidro.conta.model.Transaction;
import org.springframework.data.repository.ListCrudRepository;

public interface TransactionRepository extends ListCrudRepository<Transaction, Integer> {
}
