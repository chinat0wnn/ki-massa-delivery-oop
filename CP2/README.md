# 🍔 KI MASSA! - Sistema de Delivery (CP2)

> 🚀 Evolução do sistema de delivery com foco em **Herança, Polimorfismo, Sobrescrita e Sobrecarga de Métodos**.

---

## 👥 Equipe

* **Beatriz Gonçalves da Silva** – RGM: 42640954
* **Enzo Moraes Sousa** – RGM: 47766786
* **Breno Brasil da Silva** – RGM: 48365963
* **Jean Phillipe Ferreira Lopes** – RGM: 48186066

---

## 🎯 O que mudou no CP2?

O CP2 refatora o sistema do CP1 aplicando conceitos avançados de **Programação Orientada a Objetos**:

| Conceito | Implementação |
|----------|---------------|
| **Herança** | `Usuario` → `Cliente`, `Entregador`, `Restaurante` |
| **Sobrescrita (`@Override`)** | `exibirInfo()`, `getTipo()`, `toString()` em todas as subclasses |
| **`super()`** | Construtores de todas as subclasses chamam `super(nome, telefone)` |
| **`super.metodo()`** | `super.exibirInfo()` utilizado em todas as subclasses |
| **Polimorfismo** | `ArrayList<Usuario>` armazena objetos de diferentes subclasses |
| **Sobrecarga (Overloading)** | `calcularDesconto()`, `adicionarProduto()`, `buscar()`, construtores |

---

## 🏗️ Hierarquia de Classes

```
Usuario (superclasse)
├── Cliente (subclasse)
│   └── calcularDesconto() — sobrecarga com/sem cupom
├── Entregador (subclasse)
│   └── realizarEntrega() / finalizarEntrega()
└── Restaurante (subclasse)
    └── adicionarProduto() — sobrecarga objeto/nome+preço
```

### Classes de Apoio
* **Produto** → Itens do cardápio
* **ItemPedido** → Associação produto + quantidade
* **Pedido** → Regras de negócio e processamento

---

## ⚙️ Funcionalidades

* Cadastro de clientes, entregadores e restaurantes (todos como `Usuario`)
* Gerenciamento de cardápio por restaurante
* Criação de pedidos com seleção interativa
* Cálculo automático com descontos progressivos
* Sistema de cupons de desconto (`KIMASSA10`)
* Atribuição automática de entregadores
* Listagem polimórfica de todos os usuários
* Busca por nome e por ID (sobrecarga)
* Histórico de pedidos

---

## 🧠 Regras de Negócio

### Descontos Progressivos
| Subtotal | Desconto |
|----------|----------|
| > R$ 300 | 15% |
| > R$ 200 | 10% |
| > R$ 100 | 5% |
| ≤ R$ 100 | 0% |

### Cupom de Desconto
* Cupom `KIMASSA10` → **+10% de desconto** sobre o valor

### Taxa de Entrega
* Taxa fixa: **R$ 8,00**

---

## 📁 Estrutura

```
CP2/
├── src/
│   ├── Main.java          # Menu CLI completo
│   ├── Usuario.java       # Superclasse
│   ├── Cliente.java       # Subclasse
│   ├── Entregador.java    # Subclasse
│   ├── Restaurante.java   # Subclasse
│   ├── Produto.java       # Classe de apoio
│   ├── Pedido.java        # Classe de apoio
│   └── ItemPedido.java    # Classe de apoio
└── README.md
```

---

## 🛠️ Tecnologias

* ☕ **Java (POO)** — Java puro, sem frameworks

---

## ▶️ Como Executar

### Compilar
```bash
cd CP2/src
javac *.java
```

### Executar
```bash
java Main
```

---

## 📌 Contexto Acadêmico

Projeto desenvolvido para a disciplina de **Programação Orientada a Objetos**, com foco em:

* Herança e hierarquia de classes
* Polimorfismo com sobrescrita de métodos
* Sobrecarga de métodos (overloading)
* Uso de `@Override`, `super()` e `super.metodo()`
