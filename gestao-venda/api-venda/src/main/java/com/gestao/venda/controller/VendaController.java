package com.gestao.venda.controller;

import com.gestao.venda.model.Venda;
import com.gestao.venda.service.VendaService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/vendas")
public class VendaController {

    @Autowired
    private VendaService vendaService;

    @GetMapping
    public ResponseEntity<List<Venda>> listarTodas() {
        return ResponseEntity.ok(vendaService.listarTodas());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Venda> buscarPorId(@PathVariable Long id) {
        return vendaService.buscarPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<?> cadastrar(@Valid @RequestBody Venda venda) {
        try {
            Venda salva = vendaService.cadastrar(venda);
            return ResponseEntity.status(HttpStatus.CREATED).body(salva);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> atualizar(@PathVariable Long id,
                                        @Valid @RequestBody Venda venda) {
        try {
            Venda atualizada = vendaService.atualizar(id, venda);
            return ResponseEntity.ok(atualizada);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deletar(@PathVariable Long id) {
        try {
            vendaService.deletar(id);
            return ResponseEntity.noContent().build();
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/produto/{nomeProduto}")
    public ResponseEntity<List<Venda>> buscarPorProduto(@PathVariable String nomeProduto) {
        return ResponseEntity.ok(vendaService.buscarPorProduto(nomeProduto));
    }

    @GetMapping("/data/{dataVenda}")
    public ResponseEntity<List<Venda>> buscarPorData(@PathVariable String dataVenda) {
        return ResponseEntity.ok(vendaService.buscarPorData(dataVenda));
    }
}
