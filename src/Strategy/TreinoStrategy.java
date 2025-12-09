package Strategy;

/**
 * Padrão Strategy (Interface):
 * Define uma família de algoritmos (estratégias), encapsula
 * cada um deles e os torna intercambiáveis.
 *
 * Contexto FitLife: Um "Treino" é uma estratégia.
 * Pode ser um Treino de Força, Cardio, etc.
 */
public interface TreinoStrategy {
    void executar();
}