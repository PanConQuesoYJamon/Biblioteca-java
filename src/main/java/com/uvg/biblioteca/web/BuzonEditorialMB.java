/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.uvg.biblioteca.web;

import com.uvg.biblioteca.api.ejb.BibliotecaBeanLocal;
import com.uvg.biblioteca.api.entity.Editorial;
import jakarta.annotation.PostConstruct;
import jakarta.ejb.EJB;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Named;
import java.io.Serializable;
import java.util.List;

/**
 *
 * @author gusal
 */
@Named("buzonEditorialMB")
@ViewScoped
public class BuzonEditorialMB implements Serializable {

    private List<Editorial> editoriales;

    @EJB
    private BibliotecaBeanLocal bibliotecaBean;

    @PostConstruct
    public void init() {
        loadData();
    }

    public void loadData() {
        editoriales = bibliotecaBean.obtenerEditoriales();
    }

    public List<Editorial> getEditoriales() {
        return editoriales;
    }

    public void setEditoriales(List<Editorial> editoriales) {
        this.editoriales = editoriales;
    }
}