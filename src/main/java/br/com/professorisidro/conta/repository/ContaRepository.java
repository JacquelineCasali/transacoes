package br.com.professorisidro.conta.repository;

import br.com.professorisidro.conta.model.Conta;
import org.springframework.data.repository.ListCrudRepository;

public interface ContaRepository extends ListCrudRepository<Conta, Integer> {
}
