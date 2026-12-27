package com.marcos.cadastro.repository;

import com.marcos.cadastro.entity.Pessoa;
import com.marcos.cadastro.entity.Status;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import java.time.LocalDateTime;

public interface PessoaRepository extends JpaRepository<Pessoa, Integer> {
    long countByCpfAndIdNot(String cpf, Integer id);
    long countByTelefoneAndIdNot(String telefone, Integer id);
    long countByEmailAndCriadoEmAfter(String email, LocalDateTime inicio);
    Page<Pessoa> findByStatus(Status status, Pageable pageable);
}
