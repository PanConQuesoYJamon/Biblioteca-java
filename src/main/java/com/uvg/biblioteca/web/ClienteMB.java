/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.uvg.biblioteca.web;

import com.uvg.biblioteca.api.ejb.BibliotecaBeanLocal;
import com.uvg.biblioteca.api.entity.Cliente;
import jakarta.ejb.EJB;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Named;
import java.io.Serializable;
import java.util.List;
import org.primefaces.PrimeFaces;

@Named("clienteMB")
@ViewScoped
public class ClienteMB implements Serializable {
    
    private Cliente cliente;
    private List<Cliente> listaClientes;
    
    @EJB
    private BibliotecaBeanLocal bibliotecaBean;
    
    public void addCliente() {
        boolean agregado = bibliotecaBean.agregarCliente(cliente);
        if (agregado) {
            cliente = new Cliente();
        } else {
            abrirDialogo();
        }
    }
    
    public void cargarClientes() {
        listaClientes = bibliotecaBean.obtenerClientes(); // Implementar en el EJB
    }
    
    public void init() {
        cliente = new Cliente();
        cargarClientes(); // Inicializa la lista de clientes
    }

    public List<Cliente> getListaClientes() {
        return listaClientes;
    }

    public void setListaClientes(List<Cliente> listaClientes) {
        this.listaClientes = listaClientes;
    }
    
    public void loadData() {
        cliente = new Cliente();
    }

    public void abrirDialogo() {
        PrimeFaces current = PrimeFaces.current();
        current.executeScript("PF('dlg').show();");
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }
}
