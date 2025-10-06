package com.cinemagenta.view;

import com.cinemagenta.dao.PeliculaDAO;
import com.cinemagenta.model.Pelicula;
import com.cinemagenta.model.Genero;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;
import java.util.List;

public class MainFrame extends JFrame {

    /* --- Botones --- */
    private final JButton btnAgregar   = new JButton("Agregar");
    private final JButton btnListar    = new JButton("Listar");
    private final JButton btnBuscar    = new JButton("Buscar");
    private final JButton btnModificar = new JButton("Modificar");
    private final JButton btnEliminar  = new JButton("Eliminar");
    private final JButton btnLimpiar   = new JButton("Limpiar");
    private final JButton btnSalir     = new JButton("Salir");

    /* --- Filtros --- */
    private final JTextField txtBuscar = new JTextField(15); 
    private final JComboBox<String> cboGenero;              
    private final JTextField txtAnioDesde = new JTextField(5);
    private final JTextField txtAnioHasta = new JTextField(5);

    private final JLabel lblTitulo = new JLabel("Título:");
    private final JLabel lblGenero = new JLabel("Género:");
    private final JLabel lblAnioDesde = new JLabel("Año desde:");
    private final JLabel lblAnioHasta = new JLabel("hasta:");

    /* --- Panel filtros --- */
    private final JPanel filtros = new JPanel(new FlowLayout(FlowLayout.LEFT));

    /* --- Tabla --- */
    private final PeliculaTableModel tableModel = new PeliculaTableModel();
    private final JTable table = new JTable(tableModel);

    public MainFrame(PeliculaDAO dao) {
        super("CineMagenta - Semana 8");
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        setSize(950, 600);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // Barra de herramientas
        JToolBar tb = new JToolBar();
        tb.setFloatable(false);
        tb.add(btnAgregar);
        tb.add(btnListar);
        tb.add(btnBuscar);
        tb.add(btnModificar);
        tb.add(btnEliminar);
        tb.add(btnLimpiar);
        tb.addSeparator();
        tb.add(btnSalir);

        // Configuración de géneros
        String[] generos = new String[Genero.values().length + 1];
        generos[0] = "Todos";
        for (int i = 0; i < Genero.values().length; i++) {
            generos[i+1] = Genero.values()[i].toString();
        }
        cboGenero = new JComboBox<>(generos);

        // Panel de filtros
        filtros.add(lblTitulo);
        filtros.add(txtBuscar);
        filtros.add(lblGenero);
        filtros.add(cboGenero);
        filtros.add(lblAnioDesde);
        filtros.add(txtAnioDesde);
        filtros.add(lblAnioHasta);
        filtros.add(txtAnioHasta);

        JPanel north = new JPanel(new BorderLayout());
        north.add(tb, BorderLayout.NORTH);
        north.add(filtros, BorderLayout.SOUTH);

        add(north, BorderLayout.NORTH);
        add(new JScrollPane(table), BorderLayout.CENTER);

        // Ajustes tabla
        table.setFillsViewportHeight(true);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        // Por defecto mostramos solo el campo Título
        mostrarFiltrosTitulo();
    }

    /* --- Métodos para alternar filtros --- */
    public void mostrarFiltrosTitulo() {
        lblTitulo.setVisible(true);
        txtBuscar.setVisible(true);

        lblGenero.setVisible(false);
        cboGenero.setVisible(false);
        lblAnioDesde.setVisible(false);
        txtAnioDesde.setVisible(false);
        lblAnioHasta.setVisible(false);
        txtAnioHasta.setVisible(false);

        filtros.revalidate();
        filtros.repaint();
    }

    public void mostrarFiltrosListar() {
        lblTitulo.setVisible(true);
        txtBuscar.setVisible(true);

        lblGenero.setVisible(true);
        cboGenero.setVisible(true);
        lblAnioDesde.setVisible(true);
        txtAnioDesde.setVisible(true);
        lblAnioHasta.setVisible(true);
        txtAnioHasta.setVisible(true);

        filtros.revalidate();
        filtros.repaint();
    }

    /* --- Listeners --- */
    public void onAgregar(ActionListener l)   { btnAgregar.addActionListener(l); }
    public void onListar(ActionListener l)    { btnListar.addActionListener(l); }
    public void onBuscar(ActionListener l)    { btnBuscar.addActionListener(l); }
    public void onModificar(ActionListener l) { btnModificar.addActionListener(l); }
    public void onEliminar(ActionListener l)  { btnEliminar.addActionListener(l); }
    public void onLimpiar(ActionListener l)   { btnLimpiar.addActionListener(l); }
    public void onSalir(ActionListener l)     { btnSalir.addActionListener(l); }

    /* --- Acceso filtros --- */
    public String getBuscarTexto() { return txtBuscar.getText(); }
    public String getGeneroSeleccionado() { return (String) cboGenero.getSelectedItem(); }
    public Integer getAnioDesde() {
        try { return txtAnioDesde.getText().isBlank() ? null : Integer.parseInt(txtAnioDesde.getText().trim()); }
        catch (NumberFormatException e) { return null; }
    }
    public Integer getAnioHasta() {
        try { return txtAnioHasta.getText().isBlank() ? null : Integer.parseInt(txtAnioHasta.getText().trim()); }
        catch (NumberFormatException e) { return null; }
    }
    public void limpiarFiltros() {
        txtBuscar.setText("");
        cboGenero.setSelectedIndex(0);
        txtAnioDesde.setText("");
        txtAnioHasta.setText("");
    }

    /* --- Tabla --- */
    public void setTablaData(List<Pelicula> data) { tableModel.setData(data); }
    public Pelicula getPeliculaSeleccionada() {
        int row = table.getSelectedRow();
        if (row < 0) return null;
        return tableModel.getAt(row);
    }
}
