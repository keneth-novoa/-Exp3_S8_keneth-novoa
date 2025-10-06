package com.cinemagenta.model;

import java.time.Year;

public class Pelicula {
    private final Integer id; 
    private final String titulo; 
    private final String director;
    private final int anio; 
    private final int duracion_min;
    private final String genero;
    
    public Pelicula(String titulo, String director, int anio, int duracion_min, String genero) {
        this(null, titulo, director, anio, duracion_min, genero);
    }
    
    public Pelicula(Integer id, String titulo, String director, int anio, int duracion_min, String genero) {
        if (titulo == null || titulo.isBlank()) {
            throw new IllegalArgumentException("El título es obligatorio.");
        }
        String t = titulo.trim();
        if (t.length() > 150) {
            throw new IllegalArgumentException("El título no puede exceder los 150 caracteres.");
        }
        
        if (director != null && !director.isBlank() && director.trim().length() > 50) {
            throw new IllegalArgumentException("Director no puede exceder los 50 caracteres.");
        }
        
        int yearMax = Year.now().getValue() + 1;
        if (anio < 1888 || anio > yearMax) {
            throw new IllegalArgumentException("Año fuera de rango (1888.." + yearMax + ").");
        }
        
        if (duracion_min < 0) {
            throw new IllegalArgumentException("La película debe tener una duración en números positivos.");
        }
        
        if (genero == null || genero.isBlank()) {
            throw new IllegalArgumentException("Género obligatorio.");
        }
        
        this.id = id;
        this.titulo = titulo;
        this.director = (director == null || director.isBlank()) ? null : director.trim();
        this.anio = anio;
        this.duracion_min = duracion_min;
        this.genero = genero;
    }
    
    public Integer getId() { return id; }
    public String getTitulo() { return titulo; }
    public String getDirector() { return director; }
    public int getAnio() { return anio; }
    public int getDuracion_min() { return duracion_min; }
    public String getGenero() { return genero; }

    @Override
    public String toString() {
        return "Pelicula{" + "id=" + id + ", titulo=" + titulo + ", director=" + director +
                ", anio=" + anio + ", duracionMin=" + duracion_min + ", genero=" + genero + '}';
    }
}
