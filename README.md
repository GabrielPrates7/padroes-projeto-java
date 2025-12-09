# 🏋️ FitLife App - Padrões de Projeto (GoF)

> Projeto acadêmico para a disciplina de **Engenharia de Software**, demonstrando a aplicação prática de 5 Padrões de Projeto (Design Patterns) do catálogo GoF utilizando Java.

O sistema simula o **FitLife App**, um aplicativo de gestão de academia, onde cada funcionalidade foi arquitetada para resolver um problema de design específico.

## 👥 Integrantes
* **Gabriel Diniz Prates**
* Diogo Veloso Caetano
* Henrique Parreira Gonçalves
* João César Serwinks Silva

---

## 🧠 Padrões Implementados

### 1. Factory Method (Criacional)
**📍 Onde:** Pacote `FactoryMethod`
* **O Problema:** O sistema precisa enviar notificações por diferentes canais (Email, SMS, WhatsApp - RF13) sem encher a classe principal de condicionais (`if/else`).
* **A Solução:** Criamos a interface `Notificacao` e a fábrica `NotificacaoFactory`. A classe principal apenas solicita o tipo de notificação e a fábrica decide qual objeto instanciar, desacoplando a criação da lógica de negócio.

### 2. Observer (Comportamental)
**📍 Onde:** Pacote `Observer`
* **O Problema:** Quando um Instrutor publica um treino (RF06), todos os alunos precisam ser avisados, mas o instrutor não deve conhecer cada aluno individualmente (acoplamento).
* **A Solução:** O **Instrutor** atua como *Subject* e os **Alunos** como *Observers*. Ao publicar um treino, o instrutor dispara o método `notificarObservadores()`, que percorre a lista e atualiza automaticamente todos os alunos inscritos.

### 3. Singleton (Criacional)
**📍 Onde:** Pacote `Singleton`
* **O Problema:** Necessidade de um ponto central único para gerenciar o estado da academia (listas de alunos, instrutores) para evitar inconsistência de dados em diferentes partes do sistema.
* **A Solução:** A classe `GerenciadorAcademia` possui um construtor `private` e um método estático `getInstance()`. Isso garante que exista apenas uma única instância da classe na memória.

### 4. Strategy (Comportamental)
**📍 Onde:** Pacote `Strategy`
* **O Problema:** Um aluno pode mudar seu tipo de treino (Força, Cardio) em dias diferentes. Colocar toda a lógica dentro da classe Aluno tornaria o código complexo e rígido.
* **A Solução:** Criamos a interface `TreinoStrategy`. O `Aluno` possui um atributo desse tipo e pode trocar a estratégia de execução em tempo de execução (`setTreino`), delegando a lógica do exercício para a estratégia selecionada.

### 5. Decorator (Estrutural)
**📍 Onde:** Pacote `Decorator`
* **O Problema:** Necessidade de adicionar responsabilidades extras a um exercício (como "Aquecimento" ou "Carga Extra") sem criar uma explosão de subclasses.
* **A Solução:** O `ExercicioDecorator` "embrulha" o exercício base. Isso permite empilhar funcionalidades dinamicamente, como:
```java

🛠️ Tecnologias
Linguagem: Java

IDE: IntelliJ IDEA

🚀 Como rodar
Clone este repositório.

Abra o projeto no IntelliJ IDEA.

Aguarde a indexação dos arquivos.

Execute a classe Main para ver a demonstração dos padrões no console.
new CargaExtraDecorator(new AquecimentoDecorator(new ExercicioBase("Supino")));
