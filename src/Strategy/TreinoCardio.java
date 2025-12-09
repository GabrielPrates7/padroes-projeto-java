package Strategy;

// Estratégia Concreta 2
public class TreinoCardio implements TreinoStrategy {
    @Override
    public void executar() {
        System.out.println("Executando Treino de Cardio:");
        System.out.println("- 20 min Esteira (Corrida)");
        System.out.println("- 15 min Bicicleta");
        System.out.println("- 10 min Elíptico");
    }
}