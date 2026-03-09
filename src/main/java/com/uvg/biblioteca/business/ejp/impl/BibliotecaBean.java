/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.uvg.biblioteca.business.ejp.impl;

import com.uvg.biblioteca.api.ejb.BibliotecaBeanLocal;
import com.uvg.biblioteca.api.entity.Autor;
import com.uvg.biblioteca.api.entity.Cliente;
import com.uvg.biblioteca.api.entity.Editorial;
import com.uvg.biblioteca.api.entity.Genero;
import com.uvg.biblioteca.api.entity.Libro;
import com.uvg.biblioteca.api.entity.Prestamo;
import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author gusal
 */
@Stateless
public class BibliotecaBean implements BibliotecaBeanLocal {

    @PersistenceContext(unitName = "bibliotecaPU")
    private EntityManager em;
    
    @Override
    public boolean agregarAutor(Autor autor) {
        try {
            em.persist(autor);
            return true;
        } catch (Exception ex) {
            System.out.println("Método agregarAutor Error: " + ex.getMessage());
            return false;
        }
    }

    @Override
    public List<Autor> obtenerAutores() {
        try {
            return em.createQuery("SELECT a FROM Autor a", Autor.class).getResultList();
        } catch (Exception ex) {
            System.out.println("Error al obtener autores: " + ex.getMessage());
            return new ArrayList<>();
        }
    }

    @Override
    public boolean agregarEditorial(Editorial editorial) {
        try {
            em.persist(editorial);
            return true;
        } catch (Exception ex) {
            System.out.println("Método agregarEditorial Error: " + ex.getMessage());
            return false;
        }
    }

    @Override
    public List<Editorial> obtenerEditoriales() {
        try {
            return em.createQuery("SELECT e FROM Editorial e", Editorial.class).getResultList();
        } catch (Exception ex) {
            System.out.println("Error al obtener editoriales: " + ex.getMessage());
            return new ArrayList<>();
        }
    }

    @Override
    public boolean agregarGenero(Genero genero) {
        try {
            em.persist(genero);
            return true;
        } catch (Exception ex) {
            System.out.println("Método agregarGenero Error: " + ex.getMessage());
            return false;
        }
    }

    @Override
    public List<Genero> obtenerGeneros() {
        try {
            return em.createQuery("SELECT g FROM Genero g", Genero.class).getResultList();
        } catch (Exception ex) {
            System.out.println("Error al obtener géneros: " + ex.getMessage());
            return new ArrayList<>();
        }
    }

    @Override
    public boolean agregarCliente(Cliente cliente) {
        try {
            em.persist(cliente);
            return true;
        } catch (Exception ex) {
            System.out.println("Método agregarCliente Error: " + ex.getMessage());
            return false;
        }
    }

    @Override
    public List<Cliente> obtenerClientes() {
        try {
            return em.createQuery("SELECT c FROM Cliente c", Cliente.class).getResultList();
        } catch (Exception ex) {
            System.out.println("Error al obtener clientes: " + ex.getMessage());
            return new ArrayList<>();
        }
    }

    @Override
    public boolean agregarLibro(Libro libro) {
        try {
            em.persist(libro);
            return true;
        } catch (Exception ex) {
            System.out.println("Método agregarLibro Error: " + ex.getMessage());
            return false;
        }
    }

    @Override
    public List<Libro> obtenerLibros() {
        try {
            return em.createQuery("SELECT l FROM Libro l", Libro.class).getResultList();
        } catch (Exception ex) {
            System.out.println("Error al obtener libros: " + ex.getMessage());
            return new ArrayList<>();
        }
    }

    @Override
    public boolean agregarPrestamo(Prestamo prestamo) {
        try {
            em.persist(prestamo);
            return true;
        } catch (Exception ex) {
            System.out.println("Método agregarPrestamo Error: " + ex.getMessage());
            return false;
        }
    }

    @Override
    public List<Prestamo> obtenerPrestamos() {
        try {
            return em.createQuery("SELECT p FROM Prestamo p", Prestamo.class).getResultList();
        } catch (Exception ex) {
            System.out.println("Error al obtener préstamos: " + ex.getMessage());
            return new ArrayList<>();
        }
    }
}
