package com.cinemagenta.view;

import com.cinemagenta.model.Pelicula;
import java.util.List;
import java.util.ArrayList;
import javax.swing.table.AbstractTableModel;

public class PeliculaTableModel extends AbstractTableModel {
    private final String[] cols = {"ID","Título","Director","Año","Duración","Género"};
    private List<Pelicula> data = new ArrayList<>();
    
    public void setData(List<Pelicula> data) {
        this.data = data != null ? data : new ArrayList<>();
        fireTableDataChanged();
    }
    
    public Pelicula getAt(int row) { return data.get(row); }
    
    @Override public int getRowCount() { return data.size(); }
    @Override public int getColumnCount() { return cols.length; }
    @Override public String getColumnName(int c) { return cols[c]; }
    
    @Override public Object getValueAt(int row, int col) {
        Pelicula p = data.get(row);
        return switch (col) {
            case 0 -> p.getId();
            case 1 -> p.getTitulo();
            case 2 -> p.getDirector();
            case 3 -> p.getAnio();
            case 4 -> {
                int total = p.getDuracion_min();
                int horas = total / 60;
                int minutos = total % 60;
                yield String.format("%dh %02dm", horas, minutos); // ejemplo: 2h 28m
            }
            case 5 -> p.getGenero();
            default -> null;
        };
    }
}
