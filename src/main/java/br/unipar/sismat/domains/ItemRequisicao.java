package br.unipar.sismat.domains;

public class ItemRequisicao extends BaseEntity {

    private Requisicao requisicao;
    private Produto produto;
    private Integer quantidade;

    public Requisicao getRequisicao() {
        return requisicao;
    }

    public void setRequisicao(Requisicao requisicao) {
        this.requisicao = requisicao;
    }

    public Produto getProduto() {
        return produto;
    }

    public void setProduto(Produto produto) {
        this.produto = produto;
    }

    public Integer getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(Integer quantidade) {
        this.quantidade = quantidade;
    }

    @Override
    public String toString() {
        return "ItemRequisicao{id=" + getId()
                + ", produto=" + (produto != null ? produto.getDescricao() : null)
                + ", quantidade=" + quantidade
                + '}';
    }
}
