package br.edu.vendas.controller;

import br.edu.vendas.model.Marca;
import br.edu.vendas.service.MarcaService;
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
public class MarcaController implements Serializable {

    @Inject
    private MarcaService marcaService;

    private Marca marca;
    private List<Marca> marcas;

    @PostConstruct
    public void init() {
        novaMarca();
        listar();
    }

    public void novaMarca() {
        marca = new Marca();
    }

    public void listar() {
        marcas = marcaService.listarTodos();
    }

    public void salvar() {
        try {
            marcaService.salvar(marca);
            listar();
            novaMarca();

            mensagem(FacesMessage.SEVERITY_INFO,
                    "Marca salva com sucesso!");

        } catch (IllegalArgumentException e) {
            mensagem(FacesMessage.SEVERITY_WARN,
                    e.getMessage());

        } catch (Exception e) {
            mensagem(FacesMessage.SEVERITY_ERROR,
                    "Erro ao salvar a marca.");
        }
    }

    public void editar(Marca selecionada) {
        marca = marcaService.buscarPorId(selecionada.getId());
    }

    public void excluir(Marca selecionada) {
        try {
            marcaService.excluir(selecionada.getId());
            listar();
            novaMarca();

            mensagem(FacesMessage.SEVERITY_INFO,
                    "Marca excluída com sucesso!");

        } catch (Exception e) {
            mensagem(FacesMessage.SEVERITY_ERROR,
                    "Não foi possível excluir a marca.");
        }
    }

    private void mensagem(FacesMessage.Severity severidade,
                          String texto) {
        FacesContext.getCurrentInstance().addMessage(
                null, new FacesMessage(severidade, texto, null)
        );
    }

    public Marca getMarca() {
        return marca;
    }

    public void setMarca(Marca marca) {
        this.marca = marca;
    }

    public List<Marca> getMarcas() {
        return marcas;
    }
}