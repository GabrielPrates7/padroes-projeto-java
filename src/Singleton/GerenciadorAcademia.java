package Singleton;

import java.util.ArrayList;
import java.util.List;

/**
 * Padrão Singleton:
 * Garante que exista apenas UMA instância de uma classe e fornece
 * um ponto de acesso global a ela.
 *
 * Contexto FitLife: Precisamos de um único "Gerenciador" para
 * controlar as matrículas e listas de alunos e instrutores,
 * evitando múltiplas "gerências" inconsistentes.
 */
public class GerenciadorAcademia {

    // 1. A única instância da classe (começa nula)
    private static GerenciadorAcademia instancia;

    private List<String> alunosMatriculados = new ArrayList<>();
    private List<String> instrutoresContratados = new ArrayList<>();

    // 2. O construtor é PRIVADO, ninguém de fora pode dar "new"
    private GerenciadorAcademia() {
        System.out.println("Gerenciador da Academia FitLife iniciado.");
    }

    // 3. O método público estático que dá acesso à instância
    public static GerenciadorAcademia getInstance() {
        // "Lazy initialization": só cria se não existir
        if (instancia == null) {
            instancia = new GerenciadorAcademia();
        }
        return instancia;
    }

    // Métodos de exemplo do gerenciador
    public void matricularAluno(String nome) {
        System.out.println("Matriculando aluno: " + nome);
        alunosMatriculados.add(nome);
    }

    public void contratarInstrutor(String nome) {
        System.out.println("Contratando instrutor: " + nome);
        instrutoresContratados.add(nome);
    }

    public void listarAlunos() {
        System.out.println("--- Alunos Matriculados ---");
        for (String aluno : alunosMatriculados) {
            System.out.println("- " + aluno);
        }
    }
}