package com.cinemagenta.view;

import com.cinemagenta.model.Pelicula;
import com.cinemagenta.model.Genero;

import javax.swing.*;
import java.awt.*;

public class PeliculaFormDialog extends JDialog {
    private JTextField txtTitulo = new JTextField(30);
    private JTextField txtDirector = new JTextField(30);
    private JTextField txtAnio = new JTextField(6);
    private JTextField txtDuracion = new JTextField(6);
    private JComboBox<String> cboGenero;

    private Pelicula result = null;

    public PeliculaFormDialog(Frame owner, String title, Pelicula actual) {
        super(owner, title, true);
        String[] generos = new String[Genero.values().length];
        for (int i = 0; i < Genero.values().length; i++) {
            generos[i] = Genero.values()[i].toString();
        }
        this.cboGenero = new JComboBox<>(generos);
        setLayout(new BorderLayout());

        JPanel form = new JPanel(new GridLayout(0,2,8,8));
        form.setBorder(BorderFactory.createEmptyBorder(12,12,12,12));
        form.add(new JLabel("Título*"));   form.add(txtTitulo);
        form.add(new JLabel("Director"));  form.add(txtDirector);
        form.add(new JLabel("Año*"));      form.add(txtAnio);
        form.add(new JLabel("Duración(min)*")); form.add(txtDuracion);
        form.add(new JLabel("Género*"));   form.add(cboGenero);

        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton btnGuardar = new JButton("Guardar");
        JButton btnLimpiar = new JButton("Limpiar");
        JButton btnCancelar= new JButton("Cancelar");
        buttons.add(btnLimpiar); buttons.add(btnCancelar); buttons.add(btnGuardar);

        add(form, BorderLayout.CENTER);
        add(buttons, BorderLayout.SOUTH);
        pack();
        setLocationRelativeTo(owner);

        if (actual != null) {
            txtTitulo.setText(actual.getTitulo());
            txtDirector.setText(actual.getDirector() == null ? "" : actual.getDirector());
            txtAnio.setText(String.valueOf(actual.getAnio()));
            txtDuracion.setText(String.valueOf(actual.getDuracion_min()));
            cboGenero.setSelectedItem(actual.getGenero());
        } else {
            cboGenero.setSelectedIndex(0);
        }

        btnLimpiar.addActionListener(e -> {
            txtTitulo.setText(""); txtDirector.setText(""); txtAnio.setText("");
            txtDuracion.setText(""); cboGenero.setSelectedIndex(0);
        });

        btnCancelar.addActionListener(e -> { result = null; dispose(); });

        btnGuardar.addActionListener(e -> onGuardar());
    }

    private void onGuardar() {
        try {
            String titulo = txtTitulo.getText().trim();
            String director = txtDirector.getText().trim();
            int anio = Integer.parseInt(txtAnio.getText().trim());
            int dur  = Integer.parseInt(txtDuracion.getText().trim());
            String genero = (String) cboGenero.getSelectedItem();

            if (director.isEmpty()) director = null;

            result = new Pelicula(titulo, director, anio, dur, genero);
            dispose();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Año y duración deben ser números enteros.",
                    "Validación", JOptionPane.WARNING_MESSAGE);
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(),
                    "Validación", JOptionPane.WARNING_MESSAGE);
        }
    }

    public Pelicula showDialog() {
        setVisible(true);
        return result;
    }
}
