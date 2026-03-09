package com.uvg.biblioteca.web;

import com.uvg.biblioteca.api.ejb.BibliotecaBeanLocal;
import com.uvg.biblioteca.api.entity.Cliente;
import jakarta.ejb.EJB;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Named;
import java.io.Serializable;
import java.util.List;

@Named("buzonClienteMB")
@ViewScoped
public class BuzonClienteMB implements Serializable {

    private List<Cliente> clientes;

    @EJB
    private BibliotecaBeanLocal bibliotecaBean;

    public void loadData() {
        clientes = bibliotecaBean.obtenerClientes();
    }

    public List<Cliente> getClientes() {
        return clientes;
    }

    public void setClientes(List<Cliente> clientes) {
        this.clientes = clientes;
    }
}
