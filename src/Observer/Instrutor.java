package Observer;

public class Instrutor extends Sujeito{
    private String nome;

    public Instrutor(String nome) {
        this.nome = nome;
    }

    public void publicarTreino(String treino){
        System.out.println(nome + " publicou o treino: " + treino);
        notificarObservadores("Novo treino está Disponivel: " + treino);
    }
}
