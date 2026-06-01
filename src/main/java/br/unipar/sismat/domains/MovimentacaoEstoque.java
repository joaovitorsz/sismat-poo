package br.unipar.sismat.domains;

import br.unipar.sismat.enums.TipoMovimentacaoEnum;
import java.util.Date;

public class MovimentacaoEstoque extends BaseEntity {

    private Produto produto;
    private TipoMovimentacaoEnum tipoMovimentacao;
    private Integer quantidade;
    private Date dataMovimentacao;

    public Produto getProduto() {
        return produto;
    }

    public void setProduto(Produto produto) {
        this.produto = produto;
    }

    public TipoMovimentacaoEnum getTipoMovimentacao() {
        return tipoMovimentacao;
    }

    public void setTipoMovimentacao(TipoMovimentacaoEnum tipoMovimentacao) {
        this.tipoMovimentacao = tipoMovimentacao;
    }

    public Integer getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(Integer quantidade) {
        this.quantidade = quantidade;
    }

    public Date getDataMovimentacao() {
        return dataMovimentacao;
    }

    public void setDataMovimentacao(Date dataMovimentacao) {
        this.dataMovimentacao = dataMovimentacao;
    }
}
