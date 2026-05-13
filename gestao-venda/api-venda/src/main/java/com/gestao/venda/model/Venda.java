package com.gestao.venda.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;

@Entity
@Table(name = "vendas")
public class Venda {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Descrição é obrigatória")
    private String descricao;

    @NotBlank(message = "Data da venda é obrigatória")
    private String dataVenda;

    @NotBlank(message = "Nome do produto é obrigatório")
    private String nomeProduto;

    @NotNull(message = "Valor do produto é obrigatório")
    @Positive(message = "Valor do produto deve ser positivo")
    private Double valorProduto;

    @NotNull(message = "Quantidade é obrigatória")
    @PositiveOrZero(message = "Quantidade deve ser zero ou positiva")
    private Integer qtd;

    // Calculado automaticamente: valorProduto * qtd
    private Double valorTotalVenda;

    // Constructors
    public Venda() {}

    public Venda(String descricao, String dataVenda, String nomeProduto,
                 Double valorProduto, Integer qtd) {
        this.descricao = descricao;
        this.dataVenda = dataVenda;
        this.nomeProduto = nomeProduto;
        this.valorProduto = valorProduto;
        this.qtd = qtd;
        calcularValorTotal();
    }

    /**
     * Regra de negócio: calcula o valor total da venda
     * valorTotalVenda = valorProduto * qtd
     */
    @PrePersist
    @PreUpdate
    public void calcularValorTotal() {
        if (this.valorProduto != null && this.qtd != null) {
            this.valorTotalVenda = this.valorProduto * this.qtd;
        }
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }

    public String getDataVenda() { return dataVenda; }
    public void setDataVenda(String dataVenda) { this.dataVenda = dataVenda; }

    public String getNomeProduto() { return nomeProduto; }
    public void setNomeProduto(String nomeProduto) { this.nomeProduto = nomeProduto; }

    public Double getValorProduto() { return valorProduto; }
    public void setValorProduto(Double valorProduto) {
        this.valorProduto = valorProduto;
        calcularValorTotal();
    }

    public Integer getQtd() { return qtd; }
    public void setQtd(Integer qtd) {
        this.qtd = qtd;
        calcularValorTotal();
    }

    public Double getValorTotalVenda() { return valorTotalVenda; }
    // Não expor setter público: valor é sempre calculado automaticamente
}
