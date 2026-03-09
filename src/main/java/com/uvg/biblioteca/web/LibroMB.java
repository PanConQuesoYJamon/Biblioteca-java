/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.uvg.biblioteca.web;

import com.uvg.biblioteca.api.ejb.BibliotecaBeanLocal;
import com.uvg.biblioteca.api.entity.Libro;
import com.uvg.biblioteca.api.entity.Autor;
import com.uvg.biblioteca.api.entity.Editorial;
import com.uvg.biblioteca.api.entity.Genero;
import jakarta.annotation.PostConstruct;
import jakarta.ejb.EJB;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Named;
import java.io.Serializable;
import java.util.List;
import org.primefaces.PrimeFaces;

@Named("libroMB")
@ViewScoped
public class LibroMB implements Serializable {

    private Libro libro; // Objeto del libro para agregar
    private List<Autor> listaAutores; // Lista de autores disponibles
    private List<Editorial> listaEditoriales; // Lista de editoriales disponibles
    private List<Genero> listaGeneros; // Lista de géneros disponibles
    private List<Libro> listaLibros; // Lista de libros para mostrar en la vista

    @EJB
    private BibliotecaBeanLocal bibliotecaBean;

    /**
     * Método para inicializar los datos de la vista.
     */
    @PostConstruct
    public void loadData() {
        try {
            libro = new Libro();
            listaAutores = bibliotecaBean.obtenerAutores();
            listaEditoriales = bibliotecaBean.obtenerEditoriales();
            listaGeneros = bibliotecaBean.obtenerGeneros();
            cargarLibros(); // Cargar la lista de libros existentes
        } catch (Exception e) {
            FacesContext.getCurrentInstance().addMessage(null, 
                new FacesMessage(FacesMessage.SEVERITY_ERROR, "Error al cargar los datos: " + e.getMessage(), null));
        }
    }

    /**
     * Método para cargar la lista de libros.
     */
    public void cargarLibros() {
        try {
            listaLibros = bibliotecaBean.obtenerLibros(); // Llama al EJB para obtener los libros
        } catch (Exception e) {
            FacesContext.getCurrentInstance().addMessage(null, 
                new FacesMessage(FacesMessage.SEVERITY_ERROR, "Error al cargar los libros: " + e.getMessage(), null));
        }
    }

    /**
     * Método para agregar un libro a la base de datos.
     */
    public void addLibro() {
        try {
            // Verificar que todos los campos requeridos estén presentes
            if (libro.getTitulo() == null || libro.getTitulo().trim().isEmpty()) {
                FacesContext.getCurrentInstance().addMessage(null, 
                    new FacesMessage(FacesMessage.SEVERITY_WARN, "El título es obligatorio", null));
                return;
            }
            if (libro.getAnioPublicacion() == null) {
                FacesContext.getCurrentInstance().addMessage(null, 
                    new FacesMessage(FacesMessage.SEVERITY_WARN, "El año de publicación es obligatorio", null));
                return;
            }
            if (libro.getIdAutor() == null || libro.getIdEditorial() == null || libro.getIdGenero() == null) {
                FacesContext.getCurrentInstance().addMessage(null, 
                    new FacesMessage(FacesMessage.SEVERITY_WARN, "Debe seleccionar Autor, Editorial y Género", null));
                return;
            }

            // Llamar al método de agregarLibro
            boolean agregado = bibliotecaBean.agregarLibro(libro);
            if (agregado) {
                FacesContext.getCurrentInstance().addMessage(null, 
                    new FacesMessage(FacesMessage.SEVERITY_INFO, "Libro agregado exitosamente", null));
                libro = new Libro(); // Resetear el formulario
                cargarLibros(); // Actualizar la lista de libros
            } else {
                abrirDialogo(); // Si no se pudo agregar el libro, mostrar un error
            }
        } catch (Exception e) {
            FacesContext.getCurrentInstance().addMessage(null, 
                new FacesMessage(FacesMessage.SEVERITY_ERROR, "Error al guardar el libro: " + e.getMessage(), null));
        }
    }

    /**
     * Método para mostrar el diálogo de error.
     */
    public void abrirDialogo() {
        PrimeFaces current = PrimeFaces.current();
        current.executeScript("PF('dlg').show();");
    }

    // Getters y Setters
    public Libro getLibro() {
        return libro;
    }

    public void setLibro(Libro libro) {
        this.libro = libro;
    }

    public List<Autor> getListaAutores() {
        return listaAutores;
    }

    public void setListaAutores(List<Autor> listaAutores) {
        this.listaAutores = listaAutores;
    }

    public List<Editorial> getListaEditoriales() {
        return listaEditoriales;
    }

    public void setListaEditoriales(List<Editorial> listaEditoriales) {
        this.listaEditoriales = listaEditoriales;
    }

    public List<Genero> getListaGeneros() {
        return listaGeneros;
    }

    public void setListaGeneros(List<Genero> listaGeneros) {
        this.listaGeneros = listaGeneros;
    }

    public List<Libro> getListaLibros() {
        return listaLibros;
    }

    public void setListaLibros(List<Libro> listaLibros) {
        this.listaLibros = listaLibros;
    }
}
