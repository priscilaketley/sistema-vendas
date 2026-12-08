package br.edu.vendas.controller;

import br.edu.vendas.model.Categoria;
import br.edu.vendas.service.CategoriaService;
import jakarta.annotation.PostConstruct;
import jakarta.enterprise.context.SessionScoped;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.inject.Inject;
import jakarta.inject.Named;

import java.io.Serializable;
import java.util.List;
import java.util.HashSet;
import java.util.Set;

@Named
@SessionScoped
public class CategoriaController implements Serializable {

    @Inject
    private CategoriaService categoriaService;

    private Categoria categoria;
    private List<Categoria> categorias;
    private Long categoriaPaiId;

    @PostConstruct
    public void init() {
        novaCategoria();
        listar();
    }

    public void novaCategoria() {
        categoria = new Categoria();
        categoriaPaiId = null;
    }

    public void listar() {
        categorias = categoriaService.listarTodos();
    }

    public void salvar() {
        try {
            if (categoriaPaiId != null) {
                categoria.setCategoriaPai(
                        categoriaService.buscarPorId(categoriaPaiId)
                );
            } else {
                categoria.setCategoriaPai(null);
            }

            categoriaService.salvar(categoria);
            listar();
            novaCategoria();

            mensagem(FacesMessage.SEVERITY_INFO,
                    "Categoria salva com sucesso!");

        } catch (IllegalArgumentException e) {
            mensagem(FacesMessage.SEVERITY_WARN,
                    e.getMessage());

        } catch (Exception e) {
            mensagem(FacesMessage.SEVERITY_ERROR,
                    "Erro ao salvar a categoria.");
        }
    }

    public void editar(Categoria selecionada) {
        categoria = new Categoria();
        categoria.setId(selecionada.getId());
        categoria.setNome(selecionada.getNome());
        categoria.setCategoriaPai(selecionada.getCategoriaPai());

        categoriaPaiId = selecionada.getCategoriaPai() != null
                ? selecionada.getCategoriaPai().getId()
                : null;
    }

    public void excluir(Categoria selecionada) {
        try {
            categoriaService.excluir(selecionada.getId());
            listar();
            novaCategoria();

            mensagem(FacesMessage.SEVERITY_INFO,
                    "Categoria excluída com sucesso!");

        } catch (IllegalArgumentException e) {
            mensagem(FacesMessage.SEVERITY_WARN,
                    e.getMessage());

        } catch (Exception e) {
            mensagem(FacesMessage.SEVERITY_ERROR,
                    "Não foi possível excluir a categoria.");
        }
    }

    public String caminhoHierarquico(Categoria c) {
        String caminho = c.getNome();
        Categoria pai = c.getCategoriaPai();
        Set<Long> visitados = new HashSet<>();

        visitados.add(c.getId());

        while (pai != null && visitados.add(pai.getId())) {
            Categoria atual = localizarCategoria(pai.getId());

            if (atual == null) {
                break;
            }

            caminho = atual.getNome() + " > " + caminho;
            pai = atual.getCategoriaPai();
        }

        return caminho;
    }

    private Categoria localizarCategoria(Long id) {
        for (Categoria c : categorias) {
            if (c.getId().equals(id)) {
                return c;
            }
        }

        return null;
    }

    private void mensagem(FacesMessage.Severity severidade,
                          String texto) {
        FacesContext.getCurrentInstance().addMessage(
                null, new FacesMessage(severidade, texto, null)
        );
    }

    public Categoria getCategoria() {
        return categoria;
    }

    public void setCategoria(Categoria categoria) {
        this.categoria = categoria;
    }

    public List<Categoria> getCategorias() {
        return categorias;
    }

    public Long getCategoriaPaiId() {
        return categoriaPaiId;
    }

    public void setCategoriaPaiId(Long categoriaPaiId) {
        this.categoriaPaiId = categoriaPaiId;
    }
}