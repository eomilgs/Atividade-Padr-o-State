package state;

import model.Chamado;

public class EstadoAberto implements EstadoChamado {

    @Override
    public void iniciarAtendimento(Chamado chamado) {
        chamado.setEstado(new EstadoEmAtendimento());
    }

    @Override
    public void aguardarCliente(Chamado chamado) {
        System.out.println("Não é possível colocar um chamado aberto em aguardando cliente.");
    }

    @Override
    public void responderCliente(Chamado chamado) {
        System.out.println("O chamado não está aguardando resposta do cliente.");
    }

    @Override
    public void resolver(Chamado chamado) {
        System.out.println("Não é possível resolver um chamado que ainda está aberto.");
    }

    @Override
    public void cancelar(Chamado chamado) {
        chamado.setEstado(new EstadoCancelado());
    }

    @Override
    public String getNome() {
        return "Aberto";
    }
}
