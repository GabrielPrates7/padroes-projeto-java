package Decorator;

public class Main {
    public static void main(String[] args) {

        // 1. Cria o objeto base
        Exercicio supino = new ExercicioBase("Supino Reto");

        System.out.println("--- TREINO SIMPLES ---");
        supino.executar();

        // 2. Decora o supino com Aquecimento
        Exercicio supinoComAquecimento = new AquecimentoDecorator(supino);

        System.out.println("\n--- TREINO COM AQUECIMENTO ---");
        supinoComAquecimento.executar();

        // 3. Decora o objeto JÁ DECORADO (supinoComAquecimento)
        //    com CargaExtra.
        Exercicio supinoCompleto = new CargaExtraDecorator(supinoComAquecimento);

        System.out.println("\n--- TREINO COMPLETO (DECORADO DUAS VEZES) ---");
        supinoCompleto.executar();

        // 4. Também pode empilhar diretamente
        System.out.println("\n--- TREINO DE LEVANTAMENTO (DECORADO DUAS VEZES) ---");
        Exercicio levantamento = new CargaExtraDecorator(new AquecimentoDecorator(new ExercicioBase("Levantamento Terra")));
        levantamento.executar();
    }
}