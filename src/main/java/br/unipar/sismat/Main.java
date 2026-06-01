package br.unipar.sismat;

import br.unipar.sismat.domains.ItemRequisicao;
import br.unipar.sismat.domains.Produto;
import br.unipar.sismat.domains.Requisicao;
import br.unipar.sismat.domains.Usuario;
import br.unipar.sismat.enums.PerfilUsuarioEnum;
import br.unipar.sismat.enums.StatusRegistroEnum;
import br.unipar.sismat.services.AnaliseRequisicaoService;
import br.unipar.sismat.services.EntregaMaterialService;
import br.unipar.sismat.services.ProdutoService;
import br.unipar.sismat.services.RequisicaoService;
import br.unipar.sismat.services.UsuarioService;
import java.util.Date;

public class Main {

    public static void main(String[] args) {
        try {
            Usuario administrador = criarUsuarioTeste(
                    1L,
                    "Ana Administradora",
                    "Administração",
                    "ana@empresa.com",
                    PerfilUsuarioEnum.ADMINISTRADOR
            );

            Usuario solicitante = criarUsuarioTeste(
                    2L,
                    "João Sérgio Crepalli",
                    "TI",
                    "joao@empresa.com",
                    PerfilUsuarioEnum.USUARIO
            );

            Usuario estoquista = criarUsuarioTeste(
                    3L,
                    "Carlos Estoquista",
                    "Almoxarifado",
                    "carlos@empresa.com",
                    PerfilUsuarioEnum.ESTOQUISTA
            );

            UsuarioService usuarioService = new UsuarioService();
            ProdutoService produtoService = new ProdutoService();
            RequisicaoService requisicaoService = new RequisicaoService();
            AnaliseRequisicaoService analiseService = new AnaliseRequisicaoService();
            EntregaMaterialService entregaService = new EntregaMaterialService();

            // Exemplos de uso com banco:
            // usuarioService.inserir(solicitante, administrador);
            // usuarioService.inserir(estoquista, administrador);

            Produto produto = new Produto();
            produto.setCodigo("MAT-001");
            produto.setDescricao("Caderno universitário");
            produto.setUnidadeMedida("UN");
            produto.setSaldoEstoque(50);

            // produto = produtoService.inserir(produto, administrador);

            Requisicao requisicao = new Requisicao();

            ItemRequisicao item = new ItemRequisicao();
            item.setProduto(produto);
            item.setQuantidade(5);

            requisicao.addItem(item);

            // Fluxo completo com banco:
            // requisicao = requisicaoService.realizarRequisicao(requisicao, solicitante);
            // requisicao = analiseService.aprovar(requisicao.getId(), estoquista);
            // requisicao = entregaService.entregar(requisicao.getId(), estoquista);

            System.out.println("Projeto SISMAT organizado com sucesso.");
            System.out.println("Descomente os exemplos no Main para testar com banco.");

        } catch (Exception exception) {
            System.out.println("Erro: " + exception.getMessage());
        }
    }

    private static Usuario criarUsuarioTeste(
            Long id,
            String nome,
            String setor,
            String email,
            PerfilUsuarioEnum perfil) {

        Usuario usuario = new Usuario();

        usuario.setId(id);
        usuario.setNome(nome);
        usuario.setSetor(setor);
        usuario.setEmail(email);
        usuario.setSenha("123456");
        usuario.setPerfil(perfil);
        usuario.setStatusRegistro(StatusRegistroEnum.ATIVO);
        usuario.setDeletado(Boolean.FALSE);
        usuario.setDtCriacao(new Date());
        usuario.setDtAtualizacao(new Date());

        return usuario;
    }
}
