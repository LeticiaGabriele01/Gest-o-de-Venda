package com.gestao.venda.service;

import com.gestao.venda.model.Venda;
import com.gestao.venda.repository.VendaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class VendaService {

    @Autowired
    private VendaRepository vendaRepository;

    public List<Venda> listarTodas() {
        return vendaRepository.findAll();
    }

    public Optional<Venda> buscarPorId(Long id) {
        return vendaRepository.findById(id);
    }

    public Venda cadastrar(Venda venda) {
        // A regra de cálculo do valorTotalVenda é aplicada via @PrePersist no model
        return vendaRepository.save(venda);
    }

    public Venda atualizar(Long id, Venda vendaAtualizada) {
        Venda venda = vendaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Venda não encontrada com id: " + id));

        venda.setDescricao(vendaAtualizada.getDescricao());
        venda.setDataVenda(vendaAtualizada.getDataVenda());
        venda.setNomeProduto(vendaAtualizada.getNomeProduto());
        venda.setValorProduto(vendaAtualizada.getValorProduto());
        venda.setQtd(vendaAtualizada.getQtd());
        // valorTotalVenda é recalculado automaticamente via setters e @PreUpdate

        return vendaRepository.save(venda);
    }

    public void deletar(Long id) {
        vendaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Venda não encontrada com id: " + id));
        vendaRepository.deleteById(id);
    }

    public List<Venda> buscarPorProduto(String nomeProduto) {
        return vendaRepository.findByNomeProdutoContainingIgnoreCase(nomeProduto);
    }

    public List<Venda> buscarPorData(String dataVenda) {
        return vendaRepository.findByDataVenda(dataVenda);
    }
}
