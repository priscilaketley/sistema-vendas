package br.edu.vendas.service;

import br.edu.vendas.dao.ProdutoDAO;
import br.edu.vendas.dao.CategoriaDAO;
import br.edu.vendas.model.Categoria;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import java.util.List;
import java.util.HashSet;
import java.util.Set;

@ApplicationScoped
public class CategoriaService {

    @Inject
    private CategoriaDAO categoriaDAO;

    @Inject
    private ProdutoDAO produtoDAO;

    @Transactional
    public void salvar(Categoria categoria) {

        if (categoria.getNome() == null ||
                categoria.getNome().isBlank()) {
            throw new IllegalArgumentException(
                    "O nome da categoria é obrigatório."
            );
        }

        categoria.setNome(categoria.getNome().trim());

        validarHierarquia(categoria);

        if (categoria.getId() == null) {
            categoriaDAO.salvar(categoria);
        } else {
            categoriaDAO.atualizar(categoria);
        }
    }

    private void validarHierarquia(Categoria categoria) {

        Categoria pai = categoria.getCategoriaPai();
        Set<Long> visitados = new HashSet<>();

        while (pai != null) {

            Long idPai = pai.getId();

            if (idPai == null) {
                throw new IllegalArgumentException(
                        "Categoria pai inválida."
                );
            }

            if (idPai.equals(categoria.getId()) ||
                    !visitados.add(idPai)) {
                throw new IllegalArgumentException(
                        "Relacionamento circular não permitido."
                );
            }

            Categoria existente = categoriaDAO.buscarPorId(idPai);

            if (existente == null) {
                throw new IllegalArgumentException(
                        "Categoria pai não encontrada."
                );
            }

            pai = existente.getCategoriaPai();
        }
    }

    @Transactional
    public void excluir(Long id) {

        if (categoriaDAO.possuiSubcategorias(id)) {
            throw new IllegalArgumentException(
                    "Não é possível excluir uma categoria que possui subcategorias."
            );
        }

        if (produtoDAO.existeProdutoComCategoria(id)) {
            throw new IllegalArgumentException(
                    "Não é possível excluir esta categoria, pois existem produtos vinculados a ela."
            );
        }

        categoriaDAO.excluir(id);
    }

    public List<Categoria> listarTodos() {
        return categoriaDAO.listarTodos();
    }

    public Categoria buscarPorId(Long id) {
        return categoriaDAO.buscarPorId(id);
    }
}