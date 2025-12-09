package Singleton;

public class Main {
    public static void main(String[] args) {
        System.out.println("Iniciando sistema...");

        // Pega a instância do gerenciador
        GerenciadorAcademia g1 = GerenciadorAcademia.getInstance();

        // Usa a instância g1 para matricular
        // Note que seu grupo está aqui!
        g1.matricularAluno("Gabriel");
        g1.matricularAluno("Diogo");

        System.out.println("\n--- Outra parte do sistema ---");

        // Pega a instância DE NOVO em outra variável
        GerenciadorAcademia g2 = GerenciadorAcademia.getInstance();

        // Usa a instância g2 para matricular
        g2.matricularAluno("Henrique");
        g2.matricularAluno("Joao");

        System.out.println("\n--- Verificação ---");
        System.out.println("g1 é o mesmo objeto que g2? " + (g1 == g2));

        // Pede para g1 listar. Se g1 e g2 forem o mesmo objeto,
        // a lista deve conter TODOS os 4 nomes.
        System.out.println("\nListando alunos a partir de g1:");
        g1.listarAlunos();
    }
}