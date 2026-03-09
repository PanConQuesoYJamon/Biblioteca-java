/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.uvg.biblioteca.web;

import com.uvg.biblioteca.api.ejb.BibliotecaBeanLocal;
import com.uvg.biblioteca.api.entity.Autor;
import jakarta.ejb.EJB;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Named;
import java.io.Serializable;
import org.primefaces.PrimeFaces;

/**
 *
 * @author gusal
 */
@Named("autorMB")
@ViewScoped
public class AutorMB implements Serializable{
    
    private Autor autor;
    
    @EJB
    private BibliotecaBeanLocal bibliotecaBean;
    
    public void addAutor() {
        boolean agregado = bibliotecaBean.agregarAutor(autor);
        if(agregado){          
            autor = new Autor();
        }else{
            abrirDialogo();     
        }
    }
    
    public void loadData(){
        setAutor(new Autor());
    }
    
    public void addCliente(){
        bibliotecaBean.agregarAutor(getAutor());
    }

    public void abrirDialogo(){      
        PrimeFaces current = PrimeFaces.current();      
        current.executeScript("PF('dlg').show();");
    }
    
    /**
     * @return the autor
     */
    public Autor getAutor() {
        return autor;
    }

    /**
     * @param autor the autor to set
     */
    public void setAutor(Autor autor) {
        this.autor = autor;
    }
 
}