package com.uvg.biblioteca.web;

import com.uvg.biblioteca.api.ejb.BibliotecaBeanLocal;
import com.uvg.biblioteca.api.entity.Autor;
import jakarta.ejb.EJB;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Named;
import java.io.Serializable;
import java.util.List;

/**
 * autor gusal.
 */
@Named("buzonAutorMB")
@ViewScoped
public class BuzonAutorMB implements Serializable {

    private List<Autor> autores;

    @EJB
    private BibliotecaBeanLocal bibliotecaBean;

    public void loadData() {
        setAutores(bibliotecaBean.obtenerAutores());
    }

    /**
     * @return the autores
     */
    public List<Autor> getAutores() {
        return autores;
    }

    /**
     * @param autores the autores to set
     */
    public void setAutores(List<Autor> autores) {
        this.autores = autores;
    }

}
