package com.cinemagenta.model;

import java.text.Normalizer;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;

public enum Genero {
    ACCION("Acción"),
    COMEDIA("Comedia"),
    DRAMA("Drama"),
    TERROR("Terror"),
    AVENTURA("Aventura"),
    CIENCIA_FICCION("Ciencia Ficción"),
    ROMANCE("Romance"),
    ANIME("Anime");

    private final String label;

    Genero(String label) { this.label = label; }

    @Override public String toString() { return label; }

    public static List<String> labels() {
        return Arrays.stream(values()).map(Genero::toString).toList();
    }

    public static Genero fromNombre(String nombre) {
        if (nombre == null) throw new IllegalArgumentException("Género requerido.");
        String n = normalizar(nombre);
        for (Genero g : values()) {
            if (normalizar(g.label).equals(n)) return g;
        }
        throw new IllegalArgumentException("Género no válido: " + nombre + ". Use uno de : " + labels());
    }

    private static String normalizar(String s) {
        String x = Normalizer.normalize(s.trim().toLowerCase(Locale.ROOT), Normalizer.Form.NFD)
                             .replaceAll("\\p{M}+", "");
        return x.replaceAll("\\s+", " ");
    }
}
