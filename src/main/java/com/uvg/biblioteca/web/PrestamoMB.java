/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.uvg.biblioteca.web;

import com.uvg.biblioteca.api.ejb.BibliotecaBeanLocal;
import com.uvg.biblioteca.api.entity.Prestamo;
import jakarta.ejb.EJB;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Named;
import java.io.Serializable;
import org.primefaces.PrimeFaces;

@Named("prestamoMB")
@ViewScoped
public class PrestamoMB implements Serializable {
    
    private Prestamo prestamo;
    
    @EJB
    private BibliotecaBeanLocal bibliotecaBean;

    public void addPrestamo() {
    if (prestamo.getIdCliente() == null || prestamo.getIdLibro() == null) {
        System.err.println("Cliente o Libro no seleccionado");
        abrirDialogo();
        return;
    }
    boolean agregado = bibliotecaBean.agregarPrestamo(prestamo);
    if (agregado) {
        prestamo = new Prestamo();
        System.out.println("Préstamo agregado correctamente.");
    } else {
        System.err.println("Error al agregar préstamo.");
        abrirDialogo();
    }
}


    public void loadData() {
        prestamo = new Prestamo();
    }

    public void abrirDialogo() {
        PrimeFaces current = PrimeFaces.current();
        current.executeScript("PF('dlg').show();");
    }

    public Prestamo getPrestamo() {
        return prestamo;
    }

    public void setPrestamo(Prestamo prestamo) {
        this.prestamo = prestamo;
    }
}
