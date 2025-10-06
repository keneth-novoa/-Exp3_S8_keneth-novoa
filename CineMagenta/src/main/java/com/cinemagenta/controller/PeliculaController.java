package com.cinemagenta.controller;

import com.cinemagenta.dao.PeliculaDAO;
import com.cinemagenta.model.Pelicula;
import com.cinemagenta.view.MainFrame;
import com.cinemagenta.view.PeliculaFormDialog;

import javax.swing.*;
import java.util.List;

public class PeliculaController {

    private final PeliculaDAO dao;
    private final MainFrame frame;

    public PeliculaController(PeliculaDAO dao, MainFrame frame) {
        this.dao = dao;
        this.frame = frame;
        wireEvents();
        listar(); // carga inicial
    }

    private void wireEvents() {
        frame.onListar(e -> { 
            frame.mostrarFiltrosListar(); 
            listar(); 
        });
        frame.onBuscar(e -> { 
            frame.mostrarFiltrosTitulo(); 
            buscar(); 
        });
        frame.onLimpiar(e -> { 
            frame.limpiarFiltros(); 
            listar(); 
        });
        frame.onAgregar(e -> agregar());
        frame.onModificar(e -> modificarSeleccionado());
        frame.onEliminar(e -> eliminarSeleccionado());
        frame.onSalir(e -> salir());
    }

    /* LISTAR todo */
    public void listar() {
        try {
            List<Pelicula> data = dao.listar();
            frame.setTablaData(data);
        } catch (RuntimeException ex) {
            showError("Error al listar: " + causeMsg(ex));
        }
    }

    /** BUSCAR solo por título */
    public void buscar() {
        try {
            String titulo = frame.getBuscarTexto().trim();
            List<Pelicula> data = titulo.isEmpty()
                    ? dao.listar()
                    : dao.buscarPorTitulo(titulo, 100);
            frame.setTablaData(data);
        } catch (RuntimeException ex) {
            showError("Error al buscar: " + causeMsg(ex));
        }
    }

    /** AGREGAR (alta) */
    public void agregar() {
        PeliculaFormDialog dlg = new PeliculaFormDialog(frame, "Agregar película", null);
        Pelicula p = dlg.showDialog();
        if (p == null) return; // cancelado
        try {
            int id = dao.crear(p);
            showInfo("Creada. ID=" + id);
            listar();
        } catch (RuntimeException ex) {
            showError("Error al crear: " + causeMsg(ex));
        }
    }

    /** MODIFICAR registro seleccionado en la tabla */
    public void modificarSeleccionado() {
        Pelicula actual = frame.getPeliculaSeleccionada();
        if (actual == null) { 
            showInfo("Seleccione una fila."); 
            return; 
        }

        PeliculaFormDialog dlg = new PeliculaFormDialog(frame, "Modificar película", actual);
        Pelicula nueva = dlg.showDialog();
        if (nueva == null) return; // cancelado
        try {
            boolean ok = dao.actualizar(actual.getId(), nueva);
            showInfo(ok ? "Actualizada." : "No se actualizó.");
            listar();
        } catch (RuntimeException ex) {
            showError("Error al actualizar: " + causeMsg(ex));
        }
    }

    /** ELIMINAR registro seleccionado */
    public void eliminarSeleccionado() {
        Pelicula p = frame.getPeliculaSeleccionada();
        if (p == null) { 
            showInfo("Seleccione una fila."); 
            return; 
        }

        int r = JOptionPane.showConfirmDialog(frame,
                "¿Eliminar \"" + p.getTitulo() + "\" (" + p.getAnio() + ")?",
                "Confirmar eliminación", JOptionPane.YES_NO_OPTION);
        if (r != JOptionPane.YES_OPTION) return;

        try {
            boolean ok = dao.eliminar(p.getId());
            showInfo(ok ? "Eliminada." : "No se eliminó.");
            listar();
        } catch (RuntimeException ex) {
            showError("Error al eliminar: " + causeMsg(ex));
        }
    }

    /** SALIR */
    private void salir() {
        int r = JOptionPane.showConfirmDialog(
            frame, "¿Desea salir de la aplicación?", "Salir", JOptionPane.YES_NO_OPTION);
        if (r == JOptionPane.YES_OPTION) {
            frame.dispose();
            System.exit(0);
        }
    }

    /* Utilidades */
    private void showInfo(String msg) {
        JOptionPane.showMessageDialog(frame, msg, "Info", JOptionPane.INFORMATION_MESSAGE);
    }
    private void showError(String msg) {
        JOptionPane.showMessageDialog(frame, msg, "Error", JOptionPane.ERROR_MESSAGE);
    }
    private String causeMsg(Throwable t) {
        return (t.getCause() != null ? t.getCause().getMessage() : t.getMessage());
    }
}
