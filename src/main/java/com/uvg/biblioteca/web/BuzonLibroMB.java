package com.uvg.biblioteca.web;

import com.uvg.biblioteca.api.ejb.BibliotecaBeanLocal;
import com.uvg.biblioteca.api.entity.Libro;
import jakarta.ejb.EJB;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Named;
import java.io.Serializable;
import java.util.List;

@Named("buzonLibroMB")
@ViewScoped
public class BuzonLibroMB implements Serializable {

    private List<Libro> libros;

    @EJB
    private BibliotecaBeanLocal bibliotecaBean;

    public void loadData() {
        setLibros(bibliotecaBean.obtenerLibros());
    }

    public List<Libro> getLibros() {
        return libros;
    }

    public void setLibros(List<Libro> libros) {
        this.libros = libros;
    }
}
