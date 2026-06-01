package br.unipar.sismat.repositories.interfaces;

import br.unipar.sismat.domains.ItemRequisicao;
import java.sql.SQLException;
import java.util.ArrayList;

public interface ItemRequisicaoRepositoryInterface {

    ItemRequisicao inserir(ItemRequisicao item) throws SQLException;

    ArrayList<ItemRequisicao> listarPorRequisicao(Long idRequisicao) throws SQLException;
}
