package br.unipar.sismat.services;

import br.unipar.sismat.domains.Usuario;
import br.unipar.sismat.enums.PerfilUsuarioEnum;
import br.unipar.sismat.enums.StatusRegistroEnum;
import br.unipar.sismat.exceptions.NaoEncontradoException;
import br.unipar.sismat.exceptions.PermissaoNegadaException;
import br.unipar.sismat.exceptions.ValidacaoNegocioException;
import br.unipar.sismat.repositories.UsuarioRepository;
import br.unipar.sismat.repositories.interfaces.UsuarioRepositoryInterface;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Date;

public class UsuarioService {

    private final UsuarioRepositoryInterface usuarioRepository;

    public UsuarioService() {
        this.usuarioRepository = new UsuarioRepository();
    }

    public Usuario inserir(Usuario usuario, Usuario usuarioLogado)
            throws ValidacaoNegocioException, PermissaoNegadaException, SQLException {

        validarAdministrador(usuarioLogado);
        validarUsuario(usuario);

        if (usuarioRepository.findByEmail(usuario.getEmail()) != null) {
            throw new ValidacaoNegocioException("E-mail já cadastrado.");
        }

        usuario.setStatusRegistro(StatusRegistroEnum.ATIVO);
        usuario.setDeletado(Boolean.FALSE);
        usuario.setDtCriacao(new Date());
        usuario.setDtAtualizacao(new Date());

        return usuarioRepository.inserir(usuario);
    }

    public Usuario atualizar(Usuario usuario, Usuario usuarioLogado)
            throws ValidacaoNegocioException, PermissaoNegadaException,
                   NaoEncontradoException, SQLException {

        validarAdministrador(usuarioLogado);

        if (usuario == null || usuario.getId() == null) {
            throw new ValidacaoNegocioException("Informe o usuário para atualização.");
        }

        if (usuarioRepository.findById(usuario.getId()) == null) {
            throw new NaoEncontradoException("Usuário não encontrado.");
        }

        validarUsuario(usuario);
        usuario.setDtAtualizacao(new Date());

        return usuarioRepository.atualizar(usuario);
    }

    public void deletar(Long id, Usuario usuarioLogado)
            throws ValidacaoNegocioException, PermissaoNegadaException,
                   NaoEncontradoException, SQLException {

        validarAdministrador(usuarioLogado);

        if (id == null) {
            throw new ValidacaoNegocioException("Informe o ID do usuário.");
        }

        if (usuarioRepository.findById(id) == null) {
            throw new NaoEncontradoException("Usuário não encontrado.");
        }

        usuarioRepository.deletar(id);
    }

    public Usuario findById(Long id)
            throws ValidacaoNegocioException, NaoEncontradoException, SQLException {

        if (id == null) {
            throw new ValidacaoNegocioException("Informe o ID do usuário.");
        }

        Usuario usuario = usuarioRepository.findById(id);

        if (usuario == null) {
            throw new NaoEncontradoException("Usuário não encontrado.");
        }

        return usuario;
    }

    public ArrayList<Usuario> listarTodos() throws SQLException {
        return usuarioRepository.listarTodos();
    }

    private void validarUsuario(Usuario usuario) throws ValidacaoNegocioException {
        if (usuario == null) {
            throw new ValidacaoNegocioException("Informe o usuário.");
        }

        if (usuario.getNome() == null || usuario.getNome().isBlank()) {
            throw new ValidacaoNegocioException("Informe o nome do usuário.");
        }

        if (usuario.getSetor() == null || usuario.getSetor().isBlank()) {
            throw new ValidacaoNegocioException("Informe o setor do usuário.");
        }

        if (usuario.getEmail() == null || usuario.getEmail().isBlank()) {
            throw new ValidacaoNegocioException("Informe o e-mail do usuário.");
        }

        if (!usuario.getEmail().contains("@")) {
            throw new ValidacaoNegocioException("Informe um e-mail válido.");
        }

        if (usuario.getSenha() == null || usuario.getSenha().isBlank()) {
            throw new ValidacaoNegocioException("Informe a senha do usuário.");
        }

        if (usuario.getPerfil() == null) {
            throw new ValidacaoNegocioException("Informe o perfil do usuário.");
        }
    }

    private void validarAdministrador(Usuario usuarioLogado)
            throws ValidacaoNegocioException, PermissaoNegadaException {

        if (usuarioLogado == null) {
            throw new ValidacaoNegocioException("Usuário logado obrigatório.");
        }

        if (usuarioLogado.getPerfil() != PerfilUsuarioEnum.ADMINISTRADOR) {
            throw new PermissaoNegadaException(
                    "Apenas administradores podem gerenciar usuários."
            );
        }
    }
}
