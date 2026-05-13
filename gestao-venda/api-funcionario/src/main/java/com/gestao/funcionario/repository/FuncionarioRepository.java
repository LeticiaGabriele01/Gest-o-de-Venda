package com.gestao.funcionario.repository;

import com.gestao.funcionario.model.Funcionario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface FuncionarioRepository extends JpaRepository<Funcionario, Long> {

    List<Funcionario> findByCidadeIgnoreCase(String cidade);

    Optional<Funcionario> findByEmail(String email);

    List<Funcionario> findByNomeContainingIgnoreCase(String nome);
}
