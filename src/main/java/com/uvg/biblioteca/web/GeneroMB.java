/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.uvg.biblioteca.web;

import com.uvg.biblioteca.api.ejb.BibliotecaBeanLocal;
import com.uvg.biblioteca.api.entity.Genero;
import jakarta.ejb.EJB;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Named;
import java.io.Serializable;
import org.primefaces.PrimeFaces;

@Named("generoMB")
@ViewScoped
public class GeneroMB implements Serializable {

    private Genero genero;

    @EJB
    private BibliotecaBeanLocal bibliotecaBean;

    public void addGenero() {
        boolean agregado = bibliotecaBean.agregarGenero(genero);
        if (agregado) {
            genero = new Genero();
        } else {
            abrirDialogo();
        }
    }

    public void loadData() {
        genero = new Genero();
    }

    public void abrirDialogo() {
        PrimeFaces current = PrimeFaces.current();
        current.executeScript("PF('dlg').show();");
    }

    public Genero getGenero() {
        return genero;
    }

    public void setGenero(Genero genero) {
        this.genero = genero;
    }
}
