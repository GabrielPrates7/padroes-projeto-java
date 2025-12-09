package Decorator;

/**
 * O objeto concreto que será "decorado".
 */
public class ExercicioBase implements Exercicio {
    private String nome;

    public ExercicioBase(String nome) {
        this.nome = nome;
    }

    @Override
    public void executar() {
        System.out.println("Executando exercício base: " + nome);
    }
}