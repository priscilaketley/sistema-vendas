package br.edu.vendas.service;


import br.edu.vendas.dao.ProdutoDAO;
import br.edu.vendas.model.Produto;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

import java.math.BigDecimal;
import java.util.List;

@ApplicationScoped
public class ProdutoService {

    @Inject
    private ProdutoDAO produtoDAO;

    @Transactional
    public void salvar(Produto produto) {

        if (produto.getNome() == null ||
                produto.getNome().isBlank()) {
            throw new IllegalArgumentException(
                    "O nome do produto é obrigatório."
            );
        }

        produto.setNome(produto.getNome().trim());

        if (produto.getPreco() == null ||
                produto.getPreco().compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException(
                    "O preço deve ser maior que zero."
            );
        }

        if (produto.getQuantidadeEstoque() == null ||
                produto.getQuantidadeEstoque() < 0) {
            throw new IllegalArgumentException(
                    "O estoque não pode ser negativo."
            );
        }

        if (produto.getMarca() == null ||
                produto.getMarca().getId() == null) {
            throw new IllegalArgumentException(
                    "Selecione uma marca."
            );
        }

        if (produto.getCategoria() == null ||
                produto.getCategoria().getId() == null) {
            throw new IllegalArgumentException(
                    "Selecione uma categoria."
            );
        }

        if (produto.getId() == null) {
            produtoDAO.salvar(produto);
        } else {
            produtoDAO.atualizar(produto);
        }
    }

    @Transactional
    public void excluir(Long id) {
        produtoDAO.excluir(id);
    }

    public List<Produto> listarTodos() {
        return produtoDAO.listarTodos();
    }

    public Produto buscarPorId(Long id) {
        return produtoDAO.buscarPorId(id);
    }
}