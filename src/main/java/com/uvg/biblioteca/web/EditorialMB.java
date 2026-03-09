/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.uvg.biblioteca.web;

import com.uvg.biblioteca.api.ejb.BibliotecaBeanLocal;
import com.uvg.biblioteca.api.entity.Editorial;
import jakarta.ejb.EJB;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Named;
import java.io.Serializable;
import org.primefaces.PrimeFaces;

@Named("editorialMB")
@ViewScoped
public class EditorialMB implements Serializable {
    
    private Editorial editorial;
    
    @EJB
    private BibliotecaBeanLocal bibliotecaBean;
    
    public void addEditorial() {
        System.out.println("Editorial antes de persistir: " + editorial);
        boolean agregado = bibliotecaBean.agregarEditorial(editorial);
        if (agregado) {
            editorial = new Editorial();
        } else {
            abrirDialogo();
        }
    }
   
    
    public void loadData() {
        setEditorial(new Editorial());
    }
    
    public void abrirDialogo() {
        PrimeFaces current = PrimeFaces.current();
        current.executeScript("PF('dlg').show();");
    }

    public Editorial getEditorial() {
        return editorial;
    }

    public void setEditorial(Editorial editorial) {
        this.editorial = editorial;
    }
}
