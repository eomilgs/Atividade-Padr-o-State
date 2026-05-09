import model.Chamado;

public class Main {

    public static void main(String[] args) {

        System.out.println("===== CHAMADO 1 =====");

        Chamado chamado1 = new Chamado(
                "CH001",
                "Computador não liga",
                "Miguel Wilton"
        );

        chamado1.resolver();
        chamado1.iniciarAtendimento();
        chamado1.aguardarCliente();
        chamado1.resolver();
        chamado1.responderCliente();
        chamado1.resolver();
        chamado1.cancelar();

        System.out.println("\n===== CHAMADO 2 =====");

        Chamado chamado2 = new Chamado(
                "CH002",
                "Impressora sem conexão",
                "João Silva"
        );

        chamado2.cancelar();
        chamado2.iniciarAtendimento();
    }
}