/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.uvg.biblioteca.api.ejb;

import com.uvg.biblioteca.api.entity.Autor;
import com.uvg.biblioteca.api.entity.Cliente;
import com.uvg.biblioteca.api.entity.Editorial;
import com.uvg.biblioteca.api.entity.Genero;
import com.uvg.biblioteca.api.entity.Libro;
import com.uvg.biblioteca.api.entity.Prestamo;
import jakarta.ejb.Local;
import java.util.List;

/**
 *
 * @author gusal
 */
@Local
public interface BibliotecaBeanLocal {
    
   boolean agregarAutor(Autor cliente);

   List<Autor> obtenerAutores();
   
   boolean agregarEditorial(Editorial editorial);

   List<Editorial> obtenerEditoriales();
   
   boolean agregarGenero(Genero genero);

   List<Genero> obtenerGeneros();
    
   boolean agregarCliente(Cliente cliente);
    List<Cliente> obtenerClientes();
   
   boolean agregarLibro(Libro libro);

   List<Libro> obtenerLibros();
   
   boolean agregarPrestamo (Prestamo prestamo);

   List<Prestamo> obtenerPrestamos();
   
}
