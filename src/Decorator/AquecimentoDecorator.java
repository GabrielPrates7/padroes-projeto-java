package Decorator;

/**
 * Decorator Concreto 1: Adiciona aquecimento ANTES.
 */
public class AquecimentoDecorator extends ExercicioDecorator {

    public AquecimentoDecorator(Exercicio exercicioDecorado) {
        super(exercicioDecorado);
    }

    @Override
    public void executar() {
        adicionarAquecimento(); // Comportamento extra
        super.executar();      // Chama o comportamento original
    }

    private void adicionarAquecimento() {
        System.out.println("-> Adicionando 10 min de aquecimento (esteira)");
    }
}