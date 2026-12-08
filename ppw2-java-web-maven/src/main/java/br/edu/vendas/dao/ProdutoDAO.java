package br.edu.vendas.dao;

import br.edu.vendas.model.Produto;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import java.util.List;

@ApplicationScoped
public class ProdutoDAO {

    @PersistenceContext(unitName = "VendasPU")
    private EntityManager em;

    public void salvar(Produto produto) {
        em.persist(produto);
    }

    public Produto atualizar(Produto produto) {
        return em.merge(produto);
    }

    public void excluir(Long id) {
        Produto produto = buscarPorId(id);

        if (produto != null) {
            em.remove(produto);
        }
    }

    public Produto buscarPorId(Long id) {
        return em.find(Produto.class, id);
    }

    public List<Produto> listarTodos() {
        return em.createQuery(
                "SELECT p FROM Produto p " +
                        "JOIN FETCH p.marca " +
                        "JOIN FETCH p.categoria " +
                        "ORDER BY p.nome",
                Produto.class
        ).getResultList();
    }
    public boolean existeProdutoComMarca(Long marcaId) {
        Long total = em.createQuery(
                        "SELECT COUNT(p) FROM Produto p WHERE p.marca.id = :id",
                        Long.class)
                .setParameter("id", marcaId)
                .getSingleResult();

        return total > 0;
    }

    public boolean existeProdutoComCategoria(Long categoriaId) {
        Long total = em.createQuery(
                        "SELECT COUNT(p) FROM Produto p WHERE p.categoria.id = :id",
                        Long.class)
                .setParameter("id", categoriaId)
                .getSingleResult();

        return total > 0;
    }
}