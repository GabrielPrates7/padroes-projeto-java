package Observer;

public class Main {
    public static void main(String[] args) {

        Instrutor instrutor = new Instrutor("Henrique");

        Aluno a1 = new Aluno("Diogo");
        Aluno a2 = new Aluno("Joao");
        Aluno a3 = new Aluno("Gabriel");

        instrutor.adicionarObservador(a1);
        instrutor.adicionarObservador(a2);
        instrutor.adicionarObservador(a3);

        instrutor.publicarTreino("Treino de Força - Segunda");
        instrutor.publicarTreino("Treino de Cardio - Quarta");
    }
}
