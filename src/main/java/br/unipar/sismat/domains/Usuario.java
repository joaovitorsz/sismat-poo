package br.unipar.sismat.domains;

import br.unipar.sismat.enums.PerfilUsuarioEnum;

public class Usuario extends BaseEntity {

    private String nome;
    private String setor;
    private String email;
    private String senha;
    private PerfilUsuarioEnum perfil;

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getSetor() {
        return setor;
    }

    public void setSetor(String setor) {
        this.setor = setor;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getSenha() {
        return senha;
    }

    public void setSenha(String senha) {
        this.senha = senha;
    }

    public PerfilUsuarioEnum getPerfil() {
        return perfil;
    }

    public void setPerfil(PerfilUsuarioEnum perfil) {
        this.perfil = perfil;
    }

    @Override
    public String toString() {
        return "Usuario{id=" + getId()
                + ", nome='" + nome + '\''
                + ", setor='" + setor + '\''
                + ", email='" + email + '\''
                + ", perfil=" + perfil
                + '}';
    }
}
