package state;

import model.Chamado;

public class EstadoEmAtendimento implements EstadoChamado {

    @Override
    public void iniciarAtendimento(Chamado chamado) {
        System.out.println("O chamado já está em atendimento.");
    }

    @Override
    public void aguardarCliente(Chamado chamado) {
        chamado.setEstado(new EstadoAguardandoCliente());
    }

    @Override
    public void responderCliente(Chamado chamado) {
        System.out.println("O chamado não está aguardando resposta do cliente.");
    }

    @Override
    public void resolver(Chamado chamado) {
        chamado.setEstado(new EstadoResolvido());
    }

    @Override
    public void cancelar(Chamado chamado) {
        chamado.setEstado(new EstadoCancelado());
    }

    @Override
    public String getNome() {
        return "Em Atendimento";
    }
}
