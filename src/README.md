# Trabalho de Engenharia de Software: Padrões de Projeto (GoF)

**Integrantes:**  
Gabriel Diniz Prates, Diogo Veloso Caetano, Henrique Parreira Gonçalves, João César Serwinks Silva

**Sistema:**  
FitLife App (Demonstração de Conceitos)

---

Este projeto demonstra a aplicação de **5 Padrões de Projeto (Design Patterns)** do catálogo GoF, utilizando a linguagem **Java** e a temática do sistema de academia *"FitLife App"*.

---

## 1. Padrão Criacional: Factory Method

**Onde foi aplicado?**  
Pacote `FactoryMethod`.

**Por que foi aplicado (O Problema)?**  
O sistema precisa enviar diferentes tipos de notificações (Email, SMS, WhatsApp), conforme o RF13 do nosso projeto.  
Não queríamos que a classe principal (`Main`) ficasse cheia de `if/else` para decidir qual classe de notificação criar.

**Como foi aplicado (A Solução)?**  
Criamos uma interface `Notificacao` que define o contrato `enviar(mensagem)`.  
Criamos classes concretas (`NotificacaoEmail`, `NotificacaoSMS`, `NotificacaoWhats`) que implementam essa interface.  
Criamos a `NotificacaoFactory`, uma "fábrica" com um método estático `criarNotificacao(tipo)`.  
A fábrica esconde a lógica de criação (`new NotificacaoEmail()`).  
A classe `Main` apenas pede à fábrica o tipo de notificação que deseja, tornando o código principal mais limpo e desacoplado da criação de objetos.

---

## 2. Padrão Comportamental: Observer

**Onde foi aplicado?**  
Pacote `Observer`.

**Por que foi aplicado (O Problema)?**  
Quando um `Instrutor` publica um novo treino (RF06), os `Alunos` precisam ser notificados dessa mudança.  
O `Instrutor` não deve conhecer todos os alunos (baixo acoplamento).

**Como foi aplicado (A Solução)?**  
O `Instrutor` se tornou um **Sujeito (Subject)**, que "é observado".  
Ele mantém uma lista de `Observador`.  
O `Aluno` se tornou um **Observador (Observer)** e implementa o método `atualizar(mensagem)`.  
No `Main`, "inscrevemos" os alunos (`a1`, `a2`, `a3`) na lista do instrutor.  
Quando o instrutor chama `publicarTreino()`, ele também chama `notificarObservadores()`.  
Isso percorre a lista e chama o método `atualizar()` de cada aluno inscrito, informando sobre o novo treino.

---

## 3. Padrão Criacional: Singleton

**Onde foi aplicado?**  
Pacote `Singleton`.

**Por que foi aplicado (O Problema)?**  
Em nosso app, precisamos de um ponto central para gerenciar o estado da academia (lista de alunos, instrutores, etc.).  
Seria caótico se várias partes do sistema pudessem criar diferentes “Gerenciadores”, cada um com uma lista de alunos diferente.

**Como foi aplicado (A Solução)?**  
Criamos a classe `GerenciadorAcademia`.  
Seu construtor foi definido como `private`, impedindo que seja instanciada com `new` por outras classes.  
Um método estático `getInstance()` foi criado.  
Ele controla a única instância: se ela ainda não existe (`null`), ele a cria; se já existe, ele apenas a retorna.  
No `Main`, demonstramos que `g1` e `g2` apontam para o mesmo objeto na memória, compartilhando a mesma lista de alunos.

---

## 4. Padrão Comportamental: Strategy

**Onde foi aplicado?**  
Pacote `Strategy`.

**Por que foi aplicado (O Problema)?**  
Um `Aluno` pode executar diferentes tipos de treino (Força, Cardio) em dias diferentes.  
O objeto `Aluno` não deve conter a lógica de todos os treinos possíveis (ex: um `if/else` gigante).

**Como foi aplicado (A Solução)?**  
Criamos uma interface `TreinoStrategy` que define o contrato `executar()`.  
Criamos classes concretas (`TreinoForca`, `TreinoCardio`) que implementam as diferentes "estratégias" de treino.  
A classe `Aluno` (o "Contexto") passou a ter um atributo `private TreinoStrategy treinoAtual`.  
O aluno pode trocar de estratégia dinamicamente com `setTreino()`.  
Quando `aluno.executarTreino()` é chamado, ele simplesmente delega a execução para o objeto de estratégia que ele está segurando no momento.

---

## 5. Padrão Estrutural: Decorator

**Onde foi aplicado?**  
Pacote `Decorator`.

**Por que foi aplicado (O Problema)?**  
Temos um exercício básico (ex: `"Supino"`), mas queremos adicionar responsabilidades extras (como `"Aquecimento"` ou `"Carga Extra"`) sem alterar a classe `ExercicioBase` e sem criar uma explosão de subclasses (como `ExercicioComAquecimento`, `ExercicioComCarga`, `ExercicioComAquecimentoECarga`...).

**Como foi aplicado (A Solução)?**  
Criamos a interface `Exercicio` (Componente) e a classe base `ExercicioBase`.  
Criamos um `ExercicioDecorator` abstrato que "embrulha" (contém) um `Exercicio`.  
Criamos decoradores concretos (`AquecimentoDecorator`, `CargaExtraDecorator`) que herdam do `ExercicioDecorator`.  
No `Main`, "empilhamos" os decoradores:

```java
new CargaExtraDecorator(
    new AquecimentoDecorator(
        new ExercicioBase("Supino")
    )
);
