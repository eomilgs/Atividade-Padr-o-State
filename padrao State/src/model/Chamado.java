package model;

import state.EstadoAberto;
import state.EstadoChamado;

public class Chamado {

    private String codigo;
    private String descricao;
    private String solicitante;
    private EstadoChamado estadoAtual;

    public Chamado(String codigo, String descricao, String solicitante) {
        this.codigo = codigo;
        this.descricao = descricao;
        this.solicitante = solicitante;
        this.estadoAtual = new EstadoAberto();

        System.out.println("Chamado " + codigo + " criado no estado: " + estadoAtual.getNome());
    }

    public void iniciarAtendimento() {
        estadoAtual.iniciarAtendimento(this);
    }

    public void aguardarCliente() {
        estadoAtual.aguardarCliente(this);
    }

    public void responderCliente() {
        estadoAtual.responderCliente(this);
    }

    public void resolver() {
        estadoAtual.resolver(this);
    }

    public void cancelar() {
        estadoAtual.cancelar(this);
    }

    public void setEstado(EstadoChamado novoEstado) {
        this.estadoAtual = novoEstado;
        System.out.println("Chamado " + codigo + " agora está no estado: " + novoEstado.getNome());
    }

    public EstadoChamado getEstadoAtual() {
        return estadoAtual;
    }
    public String getCodigo() {
        return codigo;
    }

    public String getDescricao() {
        return descricao;
    }

    public String getSolicitante() {
        return solicitante;
    }
}