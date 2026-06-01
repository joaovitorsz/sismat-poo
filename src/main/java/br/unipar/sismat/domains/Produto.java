package br.unipar.sismat.domains;

public class Produto extends BaseEntity {

    private String codigo;
    private String descricao;
    private String unidadeMedida;
    private Integer saldoEstoque;

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public String getUnidadeMedida() {
        return unidadeMedida;
    }

    public void setUnidadeMedida(String unidadeMedida) {
        this.unidadeMedida = unidadeMedida;
    }

    public Integer getSaldoEstoque() {
        return saldoEstoque;
    }

    public void setSaldoEstoque(Integer saldoEstoque) {
        this.saldoEstoque = saldoEstoque;
    }

    @Override
    public String toString() {
        return "Produto{id=" + getId()
                + ", codigo='" + codigo + '\''
                + ", descricao='" + descricao + '\''
                + ", unidadeMedida='" + unidadeMedida + '\''
                + ", saldoEstoque=" + saldoEstoque
                + '}';
    }
}
