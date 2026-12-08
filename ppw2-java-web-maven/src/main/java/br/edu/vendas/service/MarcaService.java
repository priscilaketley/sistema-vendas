package br.edu.vendas.service;

import br.edu.vendas.dao.ProdutoDAO;
import br.edu.vendas.dao.MarcaDAO;
import br.edu.vendas.model.Marca;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import java.util.List;

@ApplicationScoped
public class MarcaService {

    @Inject
    private MarcaDAO marcaDAO;

    @Inject
    private ProdutoDAO produtoDAO;

    @Transactional
    public void salvar(Marca marca) {

        if (marca.getNome() == null || marca.getNome().isBlank()) {
            throw new IllegalArgumentException(
                    "O nome da marca é obrigatório."
            );
        }

        marca.setNome(marca.getNome().trim());

        if (marcaDAO.existeNome(marca.getNome(), marca.getId())) {
            throw new IllegalArgumentException(
                    "Já existe uma marca com esse nome."
            );
        }

        if (marca.getId() == null) {
            marcaDAO.salvar(marca);
        } else {
            marcaDAO.atualizar(marca);
        }
    }

    @Transactional
    public void excluir(Long id) {

        if (produtoDAO.existeProdutoComMarca(id)) {
            throw new IllegalArgumentException(
                    "Não é possível excluir esta marca, pois existem produtos vinculados a ela."
            );
        }

        marcaDAO.excluir(id);
    }

    public List<Marca> listarTodos() {
        return marcaDAO.listarTodos();
    }

    public Marca buscarPorId(Long id) {
        return marcaDAO.buscarPorId(id);
    }
}