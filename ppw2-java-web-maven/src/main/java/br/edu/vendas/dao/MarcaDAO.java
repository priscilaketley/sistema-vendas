package br.edu.vendas.dao;

import br.edu.vendas.model.Marca;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import java.util.List;

@ApplicationScoped
public class MarcaDAO {

    @PersistenceContext(unitName = "VendasPU")
    private EntityManager em;

    public void salvar(Marca marca) {
        em.persist(marca);
    }

    public Marca atualizar(Marca marca) {
        return em.merge(marca);
    }

    public void excluir(Long id) {
        Marca marca = buscarPorId(id);

        if (marca != null) {
            em.remove(marca);
        }
    }

    public Marca buscarPorId(Long id) {
        return em.find(Marca.class, id);
    }

    public List<Marca> listarTodos() {
        return em.createQuery(
                "SELECT m FROM Marca m ORDER BY m.nome",
                Marca.class
        ).getResultList();
    }

    public boolean existeNome(String nome, Long id) {
        return em.createQuery(
                        "SELECT COUNT(m) FROM Marca m " +
                                "WHERE LOWER(m.nome) = LOWER(:nome) " +
                                "AND (:id IS NULL OR m.id <> :id)",
                        Long.class
                )
                .setParameter("nome", nome)
                .setParameter("id", id)
                .getSingleResult() > 0;
    }
}