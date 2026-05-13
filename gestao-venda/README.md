# Gestão Venda - Spring Boot + H2

Dois microsserviços independentes, cada um com seu próprio banco H2 em memória.

---

## API Funcionario — porta 8081

### Endpoints

| Método | URL | Descrição |
|--------|-----|-----------|
| GET | /api/funcionarios | Lista todos |
| GET | /api/funcionarios/{id} | Busca por ID |
| POST | /api/funcionarios | Cadastra funcionário |
| PUT | /api/funcionarios/{id} | Atualiza funcionário |
| DELETE | /api/funcionarios/{id} | Remove funcionário |
| GET | /api/funcionarios/cidade/{cidade} | Filtra por cidade |
| GET | /api/funcionarios/nome/{nome} | Filtra por nome |

### Exemplo de cadastro (POST /api/funcionarios)
```json
{
  "nome": "João Silva",
  "telefone": "16999990000",
  "email": "joao@email.com",
  "endereco": "Rua A, 123",
  "cidade": "Araraquara",
  "salario": 3500.00,
  "dataNasc": "1990-05-15",
  "dataCadas": "2024-01-10"
}
```

### Console H2
http://localhost:8081/h2-console
- JDBC URL: `jdbc:h2:mem:funcionariodb`
- User: `sa` | Senha: *(vazio)*

---

## API Venda — porta 8082

### Endpoints

| Método | URL | Descrição |
|--------|-----|-----------|
| GET | /api/vendas | Lista todas |
| GET | /api/vendas/{id} | Busca por ID |
| POST | /api/vendas | Cadastra venda |
| PUT | /api/vendas/{id} | Atualiza venda |
| DELETE | /api/vendas/{id} | Remove venda |
| GET | /api/vendas/produto/{nome} | Filtra por produto |
| GET | /api/vendas/data/{data} | Filtra por data |

### Exemplo de cadastro (POST /api/vendas)
```json
{
  "descricao": "Venda de notebook",
  "dataVenda": "2024-06-01",
  "nomeProduto": "Notebook Dell",
  "valorProduto": 3500.00,
  "qtd": 2
}
```

### Resposta (valorTotalVenda calculado automaticamente)
```json
{
  "id": 1,
  "descricao": "Venda de notebook",
  "dataVenda": "2024-06-01",
  "nomeProduto": "Notebook Dell",
  "valorProduto": 3500.00,
  "qtd": 2,
  "valorTotalVenda": 7000.00
}
```

> **Regra de negócio:** `valorTotalVenda = valorProduto × qtd`  
> Calculado automaticamente via `@PrePersist` / `@PreUpdate`, não precisa ser enviado no body.

### Console H2
http://localhost:8082/h2-console
- JDBC URL: `jdbc:h2:mem:vendadb`
- User: `sa` | Senha: *(vazio)*

---

## Como rodar

```bash
# API Funcionario
cd api-funcionario
mvn spring-boot:run

# API Venda (outro terminal)
cd api-venda
mvn spring-boot:run
```

Requisito: **Java 17+** e **Maven 3.8+**
