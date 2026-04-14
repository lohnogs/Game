# Dungeon Quest

Um jogo de batalha em **Java** com foco em **programação orientada a objetos**, onde heróis enfrentam inimigos em combates estratégicos.

O projeto foi estruturado com separação em **model, service e ui**, seguindo boas práticas de organização de código para facilitar manutenção, escalabilidade e reutilização.

---

##  Funcionalidades

- 🧙 Escolha entre diferentes tipos de heróis
- ⚔️ Sistema de batalha separado em camada de serviço
- 👹 Inimigos variados, como Goblin, Orc e Dragão
- 🧩 Arquitetura organizada por responsabilidades
- 🖥️ Interface de jogo separada da lógica
- ♻️ Uso de herança e polimorfismo

---

##  Tecnologias Utilizadas

- **Java**
- **Programação Orientada a Objetos (POO)**
- **IntelliJ IDEA**

---

## 📂 Estrutura do Projeto

```text
src/
└── main/java/dungeonquest
    ├── model
    │   ├── heroi
    │   │   ├── Heroi.java
    │   │   ├── Guerreiro.java
    │   │   └── Mago.java
    │   ├── inimigo
    │   │   ├── Inimigo.java
    │   │   ├── Goblin.java
    │   │   ├── Orc.java
    │   │   └── Dragao.java
    │   └── Personagem.java
    ├── service
    │   └── BatalhaService.java
    ├── ui
    │   └── GameUI.java
    └── Main.java
```

---

## ▶️ Como Executar

1. Clone o repositório:

```bash
git clone https://github.com/lohnogs/Game.git
```

2. Abra no **IntelliJ IDEA**

3. Execute a classe:

```java
Main.java
```

---

##  Conceitos Aplicados

Este projeto demonstra na prática:

- Herança
- Polimorfismo
- Encapsulamento
- Separação de responsabilidades
- Arquitetura em camadas
- Reutilização de código

---

## Aprendizados

Durante o desenvolvimento deste projeto, foram praticados conceitos essenciais de **POO, separação de responsabilidades e organização em camadas**, reforçando boas práticas utilizadas no mercado.

---

## 👨‍💻 Autor

Desenvolvido por **Nogueira** como projeto de estudos em **Java e POO**.
