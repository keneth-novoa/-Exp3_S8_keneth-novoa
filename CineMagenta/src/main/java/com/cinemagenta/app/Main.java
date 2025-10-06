package com.cinemagenta.app;

import com.cinemagenta.controller.AppController;
import com.cinemagenta.dao.DatabaseConnection;

public class Main {
    public static void main(String[] args) {
        // Probar conexión primero
        DatabaseConnection.test();

        // Iniciar la aplicación
        new AppController().start();
    }
}
