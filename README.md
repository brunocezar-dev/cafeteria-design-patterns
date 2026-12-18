# ☕ Cafeteria — Padrões de Projeto em Java Puro

Sistema de pedidos de uma cafeteria via console, criado para o **Desafio de Projeto**
do curso *Design Patterns com Java: Dos Clássicos (GoF) ao Spring Framework* (DIO).

O objetivo é mostrar, em um cenário simples e fácil de entender, **onde e por que**
cada padrão de projeto resolve um problema real.

## 🎯 Padrões aplicados

| Padrão | Onde está | Problema que resolve |
|---|---|---|
| **Singleton** | `Cardapio` e `Estoque` | Só pode existir um cardápio e um estoque; todos os pedidos precisam enxergar os mesmos dados. |
| **Strategy** | `Desconto` e `FormaPagamento` | Regras de desconto e formas de pagamento variam e podem ser trocadas sem alterar o restante do código. |
| **Facade** | `PedidoFacade` | Finalizar um pedido envolve vários passos (montar, validar estoque, calcular, cobrar, baixar estoque, comprovante). O cliente do sistema chama apenas `finalizarPedido()`. |

### Singleton
`Cardapio` e `Estoque` usam o modelo *lazy holder*: construtor privado e instância criada
somente quando acessada pela primeira vez, de forma segura para threads.

### Strategy
- **Descontos:** `SemDesconto`, `DescontoPercentual` (fidelidade, aniversário etc.) e `DescontoValorFixo` (cupom).
- **Pagamentos:** `Pix`, `CartaoCredito` e `Dinheiro` (com cálculo de troco).

Para criar uma nova regra, basta implementar a interface; nenhuma classe existente precisa mudar.

### Facade
`PedidoFacade.finalizarPedido(...)` executa o fluxo completo e garante que o estoque
só é baixado **depois** do pagamento e **depois** de validar todos os itens.

## 🧱 Diagrama de classes

```mermaid
classDiagram
    class PedidoFacade {
        +finalizarPedido(cliente, itens, desconto, pagamento) Pedido
    }
    class Cardapio {
        <<Singleton>>
        +getInstance() Cardapio
        +buscar(codigo) Produto
    }
    class Estoque {
        <<Singleton>>
        +getInstance() Estoque
        +validar(produto, qtd)
        +baixar(produto, qtd)
    }
    class Desconto {
        <<interface>>
        +aplicar(subtotal) BigDecimal
    }
    class FormaPagamento {
        <<interface>>
        +pagar(valor)
    }
    PedidoFacade --> Cardapio
    PedidoFacade --> Estoque
    PedidoFacade --> Desconto
    PedidoFacade --> FormaPagamento
    Desconto <|.. SemDesconto
    Desconto <|.. DescontoPercentual
    Desconto <|.. DescontoValorFixo
    FormaPagamento <|.. Pix
    FormaPagamento <|.. CartaoCredito
    FormaPagamento <|.. Dinheiro
```

## 🛡️ Tratamento de exceções

- `ProdutoNaoEncontradoException`: código inexistente no cardápio.
- `EstoqueInsuficienteException`: quantidade pedida maior que a disponível.

Se qualquer item falhar, **nada é cobrado e o estoque não é alterado**.

## 📁 Estrutura

```
src/br/com/cafeteria/
├── Main.java
├── excecoes/
├── facade/        → PedidoFacade
├── model/         → Produto, ItemPedido, Pedido
├── singleton/     → Cardapio, Estoque
└── strategy/
    ├── desconto/
    └── pagamento/
```

## ▶️ Como executar

**Requisito:** Java 17 ou superior.

```bash
# na raiz do projeto
mkdir out
javac -encoding UTF-8 -d out $(find src -name "*.java")
java -cp out br.com.cafeteria.Main
```

No Windows (PowerShell):

```powershell
mkdir out
javac -encoding UTF-8 -d out (Get-ChildItem -Recurse src -Filter *.java).FullName
java -cp out br.com.cafeteria.Main
```

Ou abra a pasta no IntelliJ IDEA e execute a classe `Main`.

> Se os acentos aparecerem estranhos no terminal do Windows, rode `chcp 65001` antes.

## 🚀 Ideias de evolução

- Adicionar o padrão **Observer** para notificar a cozinha quando um pedido for finalizado.
- Usar **Factory Method** para criar descontos a partir de um código de cupom.
- Migrar para **Spring Boot** e expor os pedidos em uma API REST.
- Testes unitários com JUnit.

## 👤 Autor

Projeto desenvolvido por mim como parte do Desafio de Projeto da DIO.
