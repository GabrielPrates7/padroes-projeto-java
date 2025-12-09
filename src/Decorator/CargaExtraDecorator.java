package Decorator;

/**
 * Decorator Concreto 2: Adiciona carga extra DEPOIS.
 */
public class CargaExtraDecorator extends ExercicioDecorator {

    public CargaExtraDecorator(Exercicio exercicioDecorado) {
        super(exercicioDecorado);
    }

    @Override
    public void executar() {
        super.executar();      // Chama o comportamento original
        adicionarCargaExtra(); // Comportamento extra
    }

    private void adicionarCargaExtra() {
        System.out.println("-> Adicionando 10kg de carga extra (drop-set)");
    }
}