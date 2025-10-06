package com.cinemagenta.controller;

import javax.swing.SwingUtilities;
import com.cinemagenta.dao.PeliculaDAO;
import com.cinemagenta.dao.PeliculaJdbcDAO;
import com.cinemagenta.view.MainFrame;

public class AppController {
    public void start() {
        SwingUtilities.invokeLater(() -> {
            PeliculaDAO dao = new PeliculaJdbcDAO();
            MainFrame frame = new MainFrame(dao); 
            new PeliculaController(dao, frame); 
            frame.setVisible(true);
        });
    }
}
