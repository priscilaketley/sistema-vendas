package br.edu.vendas.controller;

import br.edu.vendas.util.ImagemUtil;
import org.primefaces.event.FileUploadEvent;
import br.edu.vendas.model.Produto;
import br.edu.vendas.model.Marca;
import br.edu.vendas.model.Categoria;
import br.edu.vendas.service.ProdutoService;
import br.edu.vendas.service.MarcaService;
import br.edu.vendas.service.CategoriaService;

import jakarta.annotation.PostConstruct;
import jakarta.enterprise.context.SessionScoped;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.inject.Inject;
import jakarta.inject.Named;

import java.io.Serializable;
import java.util.List;

@Named
@SessionScoped
public class ProdutoController implements Serializable {

    @Inject
    private ProdutoService produtoService;

    @Inject
    private MarcaService marcaService;

    @Inject
    private CategoriaService categoriaService;

    private Produto produto;
    private List<Produto> produtos;
    private Long marcaId;
    private Long categoriaId;

    @PostConstruct
    public void init() {
        novoProduto();
        listar();
    }

    public void novoProduto() {
        produto = new Produto();
        marcaId = null;
        categoriaId = null;
    }

    public void listar() {
        produtos = produtoService.listarTodos();
    }

    public void salvar() {
        try {
            produto.setMarca(marcaId != null
                    ? marcaService.buscarPorId(marcaId)
                    : null);

            produto.setCategoria(categoriaId != null
                    ? categoriaService.buscarPorId(categoriaId)
                    : null);

            produtoService.salvar(produto);

            listar();
            novoProduto();

            mensagem(FacesMessage.SEVERITY_INFO,
                    "Produto salvo com sucesso!");

        } catch (IllegalArgumentException e) {
            mensagem(FacesMessage.SEVERITY_WARN,
                    e.getMessage());

        } catch (Exception e) {
            mensagem(FacesMessage.SEVERITY_ERROR,
                    "Erro ao salvar o produto.");
        }
    }

    public void editar(Produto selecionado) {
        produto = produtoService.buscarPorId(selecionado.getId());

        marcaId = produto.getMarca().getId();
        categoriaId = produto.getCategoria().getId();
    }

    public void excluir(Produto selecionado) {
        try {
            produtoService.excluir(selecionado.getId());

            listar();
            novoProduto();

            mensagem(FacesMessage.SEVERITY_INFO,
                    "Produto excluído com sucesso!");

        } catch (Exception e) {
            mensagem(FacesMessage.SEVERITY_ERROR,
                    "Não foi possível excluir o produto.");
        }
    }

    private void mensagem(FacesMessage.Severity severidade,
                          String texto) {
        FacesContext.getCurrentInstance().addMessage(
                null, new FacesMessage(severidade, texto, null)
        );
    }

    public List<Marca> getMarcas() {
        return marcaService.listarTodos();
    }

    public List<Categoria> getCategorias() {
        return categoriaService.listarTodos();
    }

    public void uploadImagem(FileUploadEvent event) {
        try {
            String nomeArquivo = ImagemUtil.salvar(event.getFile());

            produto.setCaminhoImagem(nomeArquivo);

            mensagem(FacesMessage.SEVERITY_INFO,
                    "Imagem carregada com sucesso!");

        } catch (IllegalArgumentException e) {
            mensagem(FacesMessage.SEVERITY_WARN,
                    e.getMessage());

        } catch (Exception e) {
            mensagem(FacesMessage.SEVERITY_ERROR,
                    "Erro ao carregar a imagem.");
        }
    }
    public Produto getProduto() {
        return produto;
    }

    public String getUrlImagem() {

        if (produto == null ||
                produto.getCaminhoImagem() == null) {
            return null;
        }

        return FacesContext.getCurrentInstance()
                .getExternalContext()
                .getRequestContextPath()
                + "/imagens/"
                + produto.getCaminhoImagem();
    }

    public void setProduto(Produto produto) {
        this.produto = produto;
    }

    public List<Produto> getProdutos() {
        return produtos;
    }

    public Long getMarcaId() {
        return marcaId;
    }

    public void setMarcaId(Long marcaId) {
        this.marcaId = marcaId;
    }

    public Long getCategoriaId() {
        return categoriaId;
    }

    public void setCategoriaId(Long categoriaId) {
        this.categoriaId = categoriaId;
    }
}