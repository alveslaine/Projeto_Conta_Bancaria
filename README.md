# 🏦 Sistema de Conta Bancária

Projeto desenvolvido em **Java** com o objetivo de praticar conceitos de **Programação Orientada a Objetos (POO)** e desenvolver um sistema simples de gerenciamento de contas bancárias.
A aplicação permite realizar operações básicas de um sistema bancário, como cadastro e gerenciamento de contas, depósitos, saques e transferências.

## 📌 Sobre o projeto

O sistema foi desenvolvido como um projeto prático para aplicar conceitos estudados durante o **Bootcamp Full Stack Java da Generation Brasil**.
A aplicação trabalha com diferentes tipos de contas bancárias e utiliza uma estrutura organizada em classes e responsabilidades, colocando em prática conceitos de orientação a objetos.

## ⚙️ Funcionalidades

- Criar contas bancárias
- Listar todas as contas
- Buscar conta pelo número
- Buscar contas pelo nome do titular
- Atualizar dados de uma conta
- Excluir uma conta
- Realizar depósitos
- Realizar saques
- Realizar transferências entre contas
- Verificar saldo disponível
- Diferenciar contas correntes e contas poupança

## 🧠 Conceitos praticados

Durante o desenvolvimento, foram aplicados conceitos importantes de Java e Programação Orientada a Objetos, como:

- Classes e objetos
- Classe abstrata
- Herança
- Polimorfismo
- Encapsulamento
- Interfaces
- Collections
- `ArrayList`
- `Optional`
- Expressões Lambda
- Streams
- Sobrescrita de métodos
- Organização do código em diferentes pacotes

## 🗂️ Estrutura do projeto

```text
src/
└── conta_bancaria/
    ├── controller/
    │   └── ContaController.java
    ├── model/
    │   ├── Conta.java
    │   ├── ContaCorrente.java
    │   └── ContaPoupanca.java
    ├── repository/
    │   └── ContaRepository.java
    ├── util/
    │   └── Cores.java
    └── Menu.java
```

### `model`

Contém as classes que representam as contas bancárias.

A classe `Conta` funciona como uma classe abstrata, enquanto `ContaCorrente` e `ContaPoupanca` representam tipos específicos de conta.

### `repository`

Define as operações que podem ser realizadas no sistema por meio da interface `ContaRepository`.

### `controller`

Responsável pela implementação das operações de gerenciamento das contas, como cadastro, consulta, atualização, exclusão e movimentações financeiras.

### `util`

Contém recursos auxiliares utilizados pela aplicação.

### `Menu.java`

Responsável pela interação do usuário com as opções disponíveis no sistema.

## 💻 Tecnologias utilizadas

- Java
- Programação Orientada a Objetos
- Git
- GitHub

## 🚀 Como executar

### 1. Clone o repositório

```bash
git clone https://github.com/alveslaine/Projeto_Conta_Bancaria.git
```

### 2. Abra o projeto

Abra o projeto em uma IDE compatível com Java, como IntelliJ IDEA, Eclipse ou Spring Tool Suite.

### 3. Execute a aplicação

Localize a classe `Menu.java` e execute o método `main` para iniciar o sistema.

## 📚 Objetivo

Este projeto faz parte da minha jornada de aprendizado em desenvolvimento de software e foi desenvolvido para colocar em prática conceitos fundamentais de **Java e Programação Orientada a Objetos**.
A construção do projeto permitiu transformar conceitos estudados em uma aplicação funcional, trabalhando principalmente com organização de código, reutilização e relacionamento entre classes.
