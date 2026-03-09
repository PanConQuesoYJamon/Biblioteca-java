package com.uvg.biblioteca.web;

import com.uvg.biblioteca.api.ejb.BibliotecaBeanLocal;
import com.uvg.biblioteca.api.entity.Prestamo;
import jakarta.ejb.EJB;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Named;
import java.io.Serializable;
import java.util.List;

@Named("buzonPrestamoMB")
@ViewScoped
public class BuzonPrestamoMB implements Serializable {
    
    private List<Prestamo> prestamos;

    @EJB
    private BibliotecaBeanLocal bibliotecaBean;

    public void loadData() {
        prestamos = bibliotecaBean.obtenerPrestamos();
    }

    public List<Prestamo> getPrestamos() {
        return prestamos;
    }

    public void setPrestamos(List<Prestamo> prestamos) {
        this.prestamos = prestamos;
    }
}
