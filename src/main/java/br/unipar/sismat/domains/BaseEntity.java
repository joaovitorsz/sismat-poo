package br.unipar.sismat.domains;

import br.unipar.sismat.enums.StatusRegistroEnum;
import java.util.Date;

public abstract class BaseEntity {

    private Long id;
    private Date dtCriacao;
    private Date dtAtualizacao;
    private Boolean deletado;
    private StatusRegistroEnum statusRegistro;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Date getDtCriacao() {
        return dtCriacao;
    }

    public void setDtCriacao(Date dtCriacao) {
        this.dtCriacao = dtCriacao;
    }

    public Date getDtAtualizacao() {
        return dtAtualizacao;
    }

    public void setDtAtualizacao(Date dtAtualizacao) {
        this.dtAtualizacao = dtAtualizacao;
    }

    public Boolean getDeletado() {
        return deletado;
    }

    public void setDeletado(Boolean deletado) {
        this.deletado = deletado;
    }

    public StatusRegistroEnum getStatusRegistro() {
        return statusRegistro;
    }

    public void setStatusRegistro(StatusRegistroEnum statusRegistro) {
        this.statusRegistro = statusRegistro;
    }
}
