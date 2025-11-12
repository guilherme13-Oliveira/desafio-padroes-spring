# Desafio Padrões de Projeto com Spring Boot

Este projeto foi desenvolvido como parte do **Desafio da DIO** para aplicar os **Padrões de Projeto (GoF)** utilizando o **Spring Boot** e boas práticas de arquitetura orientada a objetos em Java.

---

##  Tecnologias utilizadas
- **Java 17**
- **Spring Boot 3**
- **Gradle**
- **Lombok**
- **REST API (Spring Web)**

---

## Padrões de Projeto Implementados

### Singleton
Gerencia uma instância única de pedidos por meio da classe `PedidoManager`.

### Factory Method
Cria objetos do tipo `Doce` de forma centralizada e flexível, através da classe `DoceFactory`.

### Strategy
Define estratégias de desconto que podem ser trocadas em tempo de execução (exemplo: `DescontoSemanal`).

## Estrutura do Projeto
desafio-padroes-spring
├── controller
│ └── PedidoController.java
├── factory
│ └── DoceFactory.java
├── model
│ ├── Doce.java
│ └── Pedido.java
├── service
│ └── PedidoService.java
├── singleton
│ └── PedidoManager.java
├── strategy
│ ├── DescontoStrategy.java
│ └── DescontoSemanal.java
├── build.gradle
├── gradlew / gradlew.bat
├── settings.gradle
└── README.md

Este projeto faz parte do bootcamp da Digital Innovation One (DIO), no módulo Explorando Padrões de Projeto com Java e Spring Boot.

O objetivo é demonstrar a aplicação prática dos principais padrões de projeto da programação orientada a objetos, integrando-os ao ecossistema Spring.
