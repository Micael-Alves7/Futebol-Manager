# ⚽ Futebol Manager

Projeto acadêmico desenvolvido em Java para a disciplina de Algoritmos e Estruturas de Dados da ULBRA Torres.

## 📋 Sobre o projeto

O Futebol Manager é um jogo de tabuleiro inspirado na administração de clubes de futebol. Os jogadores percorrem um tabuleiro, compram clubes, recebem taxas de visita, administram seus recursos financeiros e competem para construir o maior patrimônio.

O projeto foi desenvolvido com foco na aplicação prática de estruturas de dados e conceitos de programação orientada a objetos.

## 🛠️ Tecnologias utilizadas

- Java 24
- IntelliJ IDEA Community Edition
- Programação Orientada a Objetos

## 🧩 Estruturas de dados

O projeto utiliza estruturas de dados implementadas manualmente:

- **Lista Duplamente Circular:** utilizada na representação do tabuleiro, permitindo movimentação entre as casas nos dois sentidos.
- **Pilha:** utilizada no gerenciamento das cartas do jogo e das cartas descartadas.
- **Fila:** utilizada para organizar o histórico das jogadas.

## 🎮 Funcionalidades

- Cadastro de jogadores.
- Cadastro e gerenciamento de clubes.
- Construção e organização do tabuleiro.
- Lançamento de dados e movimentação dos jogadores.
- Compra de clubes.
- Cobrança de taxas de visita.
- Controle de saldo e patrimônio.
- Sistema de patrocínios e despesas.
- Cartas Sorte/Revés.
- Gerenciamento financeiro dos jogadores.
- Venda de clubes para pagamento de dívidas.
- Sistema de classificação e definição do campeão.
- Registro do histórico da partida.

## 📁 Organização do projeto

O código-fonte está organizado em pacotes:

```text
src/
├── estruturas/
│   ├── Fila.java
│   ├── ListaDuplaCircular.java
│   ├── NoDuplo.java
│   └── Pilha.java
│
├── jogo/
│   └── Classes responsáveis pelas regras
│       e pelo gerenciamento da partida
│
├── modelo/
│   └── Classes que representam os
│       elementos e entidades do jogo
│
└── Main.java
```

## ▶️ Como executar

1. Faça o download ou clone o repositório.
2. Abra o projeto no IntelliJ IDEA.
3. Configure o JDK 24.
4. Localize a classe `Main.java`.
5. Execute o método `main`.
6. Siga as instruções apresentadas no terminal para iniciar a partida.

## 🎯 Objetivo acadêmico

O desenvolvimento deste projeto tem como objetivo consolidar os conhecimentos de algoritmos e estruturas de dados, aplicando conceitos como listas circulares, pilhas, filas, programação orientada a objetos e organização de sistemas.

## 👨‍💻 Autor

**Micael Alves Evaldt**

Curso de Análise e Desenvolvimento de Sistemas — ULBRA Torres.