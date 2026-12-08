package br.edu.vendas.dao;

import br.edu.vendas.model.Categoria;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import java.util.List;

@ApplicationScoped
public class CategoriaDAO {

    @PersistenceContext(unitName = "VendasPU")
    private EntityManager em;

    public void salvar(Categoria categoria) {
        em.persist(categoria);
    }

    public Categoria atualizar(Categoria categoria) {
        return em.merge(categoria);
    }

    public void excluir(Long id) {
        Categoria categoria = buscarPorId(id);

        if (categoria != null) {
            em.remove(categoria);
        }
    }

    public Categoria buscarPorId(Long id) {
        return em.find(Categoria.class, id);
    }

    public List<Categoria> listarTodos() {
        return em.createQuery(
                "SELECT c FROM Categoria c " +
                        "LEFT JOIN FETCH c.categoriaPai " +
                        "ORDER BY c.nome",
                Categoria.class
        ).getResultList();
    }

    public boolean possuiSubcategorias(Long id) {
        return em.createQuery(
                        "SELECT COUNT(c) FROM Categoria c " +
                                "WHERE c.categoriaPai.id = :id",
                        Long.class
                )
                .setParameter("id", id)
                .getSingleResult() > 0;
    }
}