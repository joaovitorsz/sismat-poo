package br.unipar.sismat.domains;

import br.unipar.sismat.enums.StatusRequisicaoEnum;
import java.util.ArrayList;
import java.util.Date;

public class Requisicao extends BaseEntity {

    private Usuario usuario;
    private Date dataRequisicao;
    private StatusRequisicaoEnum status;
    private String motivoRejeicao;
    private ArrayList<ItemRequisicao> itens;

    public Requisicao() {
        this.itens = new ArrayList<>();
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    public Date getDataRequisicao() {
        return dataRequisicao;
    }

    public void setDataRequisicao(Date dataRequisicao) {
        this.dataRequisicao = dataRequisicao;
    }

    public StatusRequisicaoEnum getStatus() {
        return status;
    }

    public void setStatus(StatusRequisicaoEnum status) {
        this.status = status;
    }

    public String getMotivoRejeicao() {
        return motivoRejeicao;
    }

    public void setMotivoRejeicao(String motivoRejeicao) {
        this.motivoRejeicao = motivoRejeicao;
    }

    public ArrayList<ItemRequisicao> getItens() {
        return itens;
    }

    public void setItens(ArrayList<ItemRequisicao> itens) {
        this.itens = itens;
    }

    public void addItem(ItemRequisicao item) {
        this.itens.add(item);
    }

    @Override
    public String toString() {
        return "Requisicao{id=" + getId()
                + ", usuario=" + (usuario != null ? usuario.getNome() : null)
                + ", dataRequisicao=" + dataRequisicao
                + ", status=" + status
                + ", quantidadeItens=" + (itens != null ? itens.size() : 0)
                + '}';
    }
}
