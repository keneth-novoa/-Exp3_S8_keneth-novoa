package com.cinemagenta.dao;

import com.cinemagenta.model.Pelicula;
import java.util.List;
import java.util.Optional;

public interface PeliculaDAO {
    int crear(Pelicula p);
    List<Pelicula> listar();

    Optional<Pelicula> porId(int id);
    List<Pelicula> buscarPorTitulo(String q, int limite);

    // NUEVO: Filtros semana 8
    List<Pelicula> buscarPorGenero(String genero);
    List<Pelicula> buscarPorRangoAnios(int desde, int hasta);

    boolean actualizar (int id, Pelicula p);
    boolean eliminar(int id);
}
