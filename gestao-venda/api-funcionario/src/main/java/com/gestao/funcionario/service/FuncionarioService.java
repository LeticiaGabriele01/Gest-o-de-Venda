package com.gestao.funcionario.service;

import com.gestao.funcionario.model.Funcionario;
import com.gestao.funcionario.repository.FuncionarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class FuncionarioService {

    @Autowired
    private FuncionarioRepository funcionarioRepository;

    public List<Funcionario> listarTodos() {
        return funcionarioRepository.findAll();
    }

    public Optional<Funcionario> buscarPorId(Long id) {
        return funcionarioRepository.findById(id);
    }

    public Funcionario cadastrar(Funcionario funcionario) {
        funcionarioRepository.findByEmail(funcionario.getEmail()).ifPresent(f -> {
            throw new RuntimeException("Já existe um funcionário cadastrado com o email: " + funcionario.getEmail());
        });
        return funcionarioRepository.save(funcionario);
    }

    public Funcionario atualizar(Long id, Funcionario funcionarioAtualizado) {
        Funcionario funcionario = funcionarioRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Funcionário não encontrado com id: " + id));

        funcionario.setNome(funcionarioAtualizado.getNome());
        funcionario.setTelefone(funcionarioAtualizado.getTelefone());
        funcionario.setEmail(funcionarioAtualizado.getEmail());
        funcionario.setEndereco(funcionarioAtualizado.getEndereco());
        funcionario.setCidade(funcionarioAtualizado.getCidade());
        funcionario.setSalario(funcionarioAtualizado.getSalario());
        funcionario.setDataNasc(funcionarioAtualizado.getDataNasc());
        funcionario.setDataCadas(funcionarioAtualizado.getDataCadas());

        return funcionarioRepository.save(funcionario);
    }

    public void deletar(Long id) {
        funcionarioRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Funcionário não encontrado com id: " + id));
        funcionarioRepository.deleteById(id);
    }

    public List<Funcionario> buscarPorCidade(String cidade) {
        return funcionarioRepository.findByCidadeIgnoreCase(cidade);
    }

    public List<Funcionario> buscarPorNome(String nome) {
        return funcionarioRepository.findByNomeContainingIgnoreCase(nome);
    }
}
