package Strategy;

public class Main {
    public static void main(String[] args) {

        // Cria o contexto
        Aluno aluno = new Aluno("Gabriel");

        // Cria as estratégias
        TreinoStrategy treinoDeSegunda = new TreinoForca();
        TreinoStrategy treinoDeTerca = new TreinoCardio();

        // Configura e executa a primeira estratégia
        System.out.println("--- SEGUNDA-FEIRA ---");
        aluno.setTreino(treinoDeSegunda);
        aluno.executarTreino();

        // Altera a estratégia dinamicamente
        System.out.println("\n--- TERÇA-FEIRA ---");
        aluno.setTreino(treinoDeTerca);
        aluno.executarTreino();
    }
}