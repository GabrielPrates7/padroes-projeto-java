package Decorator;

/**
 * O Decorator Abstrato.
 * Ele implementa a interface do Componente e
 * "tem um" (embrulha) Componente.
 */
public abstract class ExercicioDecorator implements Exercicio {

    // O objeto "embrulhado" (decorado)
    protected Exercicio exercicioDecorado;

    public ExercicioDecorator(Exercicio exercicioDecorado) {
        this.exercicioDecorado = exercicioDecorado;
    }

    // O Decorator delega a chamada para o objeto embrulhado
    @Override
    public void executar() {
        exercicioDecorado.executar();
    }
}