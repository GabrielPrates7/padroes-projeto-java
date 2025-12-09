package Strategy;

// Estratégia Concreta 1
public class TreinoForca implements TreinoStrategy {
    @Override
    public void executar() {
        System.out.println("Executando Treino de Força:");
        System.out.println("- Supino Reto (4x10)");
        System.out.println("- Agachamento (4x12)");
        System.out.println("- Rosca Direta (3x12)");
    }
}