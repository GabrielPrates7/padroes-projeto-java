package Strategy;

/**
 * A classe "Contexto" que usa uma Estratégia.
 * O Aluno TEM UMA Estratégia de Treino.
 */
public class Aluno {
    private String nome;
    private TreinoStrategy treinoAtual; // A estratégia

    public Aluno(String nome) {
        this.nome = nome;
    }

    // Método para trocar a estratégia dinamicamente
    public void setTreino(TreinoStrategy treino) {
        this.treinoAtual = treino;
    }

    public void executarTreino() {
        if (treinoAtual == null) {
            System.out.println(nome + " não tem treino definido.");
            return;
        }
        System.out.println(nome + " está iniciando o treino...");
        // Delega a execução para o objeto Strategy
        this.treinoAtual.executar();
    }
}