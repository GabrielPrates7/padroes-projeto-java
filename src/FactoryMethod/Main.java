package FactoryMethod;

public class Main {
    public static void main(String[] args) {

        try{
            Notificacao notificacao1 = NotificaçãoFactory.criarNotificacao("email");
            notificacao1.enviar("Seja bem vindo ao FitLifeApp!");

            Notificacao notificacao2 = NotificaçãoFactory.criarNotificacao("sms");
            notificacao2.enviar("Não esqueça de fazer o seu treino de hoje");

            Notificacao notificacao3 = NotificaçãoFactory.criarNotificacao("whats");
            notificacao3.enviar("Treino finalizado com sucesso!");

        }catch (IllegalArgumentException e){
            System.out.println(e.getMessage());

        }
    }
}