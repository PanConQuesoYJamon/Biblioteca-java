package com.uvg.biblioteca.web;

import com.uvg.biblioteca.api.ejb.BibliotecaBeanLocal;
import com.uvg.biblioteca.api.entity.Genero;
import jakarta.ejb.EJB;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Named;
import java.io.Serializable;
import java.util.List;

@Named("buzonGeneroMB")
@ViewScoped
public class BuzonGeneroMB implements Serializable {

    private List<Genero> generos;

    @EJB
    private BibliotecaBeanLocal bibliotecaBean;

    public void loadData() {
        generos = bibliotecaBean.obtenerGeneros();
    }

    public List<Genero> getGeneros() {
        return generos;
    }

    public void setGeneros(List<Genero> generos) {
        this.generos = generos;
    }
}
