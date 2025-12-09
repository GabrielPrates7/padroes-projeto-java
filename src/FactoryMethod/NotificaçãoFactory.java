package FactoryMethod;

public class NotificaçãoFactory {
    public static Notificacao criarNotificacao(String tipo){

        if(tipo == null){
            throw new IllegalArgumentException("Tipo de notificação não pode ser nulo");
        }

        switch (tipo.toLowerCase()){
            case "email":
                return new NotificacaoEmail();
            case "sms":
                return new NotificacaoSMS();
            case "whats":
                return new NotificacaoWhats();
            default:
                throw new IllegalArgumentException("Tipo de notificação inválido: " + tipo);
        }
    }
}
