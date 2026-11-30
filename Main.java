public class Main {
    public static void main(String[] args){

        Email email = new Email();
        SMS sms = new SMS();

        email.enviar("Bem vindo ao Sistema!");

        sms.enviar("Seu código é: 123456");

    }
}
    