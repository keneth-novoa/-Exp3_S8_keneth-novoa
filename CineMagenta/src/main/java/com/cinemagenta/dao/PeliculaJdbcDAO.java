package com.cinemagenta.dao;

import com.cinemagenta.model.Pelicula;

import java.sql.*;
import java.util.List;
import java.util.ArrayList;
import java.util.Optional;

public class PeliculaJdbcDAO implements PeliculaDAO {

/* ---------------------- CREAR ---------------------- */  
    @Override
    public int crear(Pelicula p) {
        final String call = "{ call sp_insertar_pelicula(?,?,?,?,?,?) }";
        try (Connection cx = DatabaseConnection.getConnection();
             CallableStatement cs = cx.prepareCall(call)) {
            
            cs.setString(1, p.getTitulo());
            cs.setString(2, p.getDirector());
            cs.setInt(3, p.getAnio());
            cs.setInt(4, p.getDuracion_min());
            cs.setString(5, p.getGenero());
            cs.registerOutParameter(6, Types.INTEGER);
            
            cs.execute();
            return cs.getInt(6); 
        } catch (SQLException e) {
            throw new RuntimeException("Error al crear la película", e);
        }
    }

/* ---------------------- LISTAR ---------------------- */    
    @Override
    public List<Pelicula> listar() {
        final String call = "{ call sp_listar_peliculas() }";
        List<Pelicula> out = new ArrayList<>();
        try (Connection cx = DatabaseConnection.getConnection();
             CallableStatement cs = cx.prepareCall(call);
             ResultSet rs = cs.executeQuery()) {
            
            while (rs.next()) {
                out.add(mapRow(rs));
            }
            return out;
        } catch (SQLException e) {
            throw new RuntimeException("Error al listar", e);
        }
    }
    
/* -------------------- BUSCAR POR ID -------------------- */ 
    @Override
    public Optional<Pelicula> porId(int id) {
        final String sql = "SELECT * FROM cartelera WHERE id=?";
        try (Connection cx = DatabaseConnection.getConnection();
             PreparedStatement ps = cx.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (!rs.next()) return Optional.empty();
                return Optional.of(mapRow(rs));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error consultando por id", e);
        }
    }
    
/* --------- BUSCAR POR TITULO (para selección en edición) --------- */
    @Override
    public List<Pelicula> buscarPorTitulo(String q, int limite) {
        final String sql = """
            SELECT * FROM cartelera
            WHERE titulo LIKE ?
            ORDER BY titulo
            LIMIT ?
        """;
        List<Pelicula> out = new ArrayList<>();
        try (Connection cx = DatabaseConnection.getConnection();
             PreparedStatement ps = cx.prepareStatement(sql)) {
            
            ps.setString(1, "%" + q + "%");
            ps.setInt(2, Math.max(1, limite));
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    out.add(mapRow(rs));
                }
            }
            return out;
        } catch (SQLException e) {
            throw new RuntimeException("Error en búsqueda por título", e);
        }
    }

/* -------------------- BUSCAR POR GENERO -------------------- */ 
    @Override
    public List<Pelicula> buscarPorGenero(String genero) {
        final String sql = "SELECT * FROM cartelera WHERE genero = ?";
        List<Pelicula> out = new ArrayList<>();
        try (Connection cx = DatabaseConnection.getConnection();
             PreparedStatement ps = cx.prepareStatement(sql)) {
            ps.setString(1, genero);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    out.add(mapRow(rs));
                }
            }
            return out;
        } catch (SQLException e) {
            throw new RuntimeException("Error en búsqueda por género", e);
        }
    }

/* -------------------- BUSCAR POR RANGO DE AÑOS -------------------- */ 
    @Override
    public List<Pelicula> buscarPorRangoAnios(int desde, int hasta) {
        final String sql = "SELECT * FROM cartelera WHERE anio BETWEEN ? AND ?";
        List<Pelicula> out = new ArrayList<>();
        try (Connection cx = DatabaseConnection.getConnection();
             PreparedStatement ps = cx.prepareStatement(sql)) {
            ps.setInt(1, desde);
            ps.setInt(2, hasta);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    out.add(mapRow(rs));
                }
            }
            return out;
        } catch (SQLException e) {
            throw new RuntimeException("Error en búsqueda por rango de años", e);
        }
    }
    
/* -------------------- ACTUALIZAR -------------------- */ 
    @Override
    public boolean actualizar(int id, Pelicula p) {
        final String sql = """
            UPDATE cartelera
                SET titulo=?, director=?, anio=?, duracion_min=?, genero=?
            WHERE id=?
        """;
        try (Connection cx = DatabaseConnection.getConnection();
             PreparedStatement ps = cx.prepareStatement(sql)) {
            
            ps.setString(1, p.getTitulo());
            ps.setString(2, p.getDirector());
            ps.setInt(3, p.getAnio());
            ps.setInt(4, p.getDuracion_min());
            ps.setString(5, p.getGenero());
            ps.setInt(6, id);
            
            return ps.executeUpdate() == 1;
        } catch (SQLException e) {
            throw new RuntimeException("Error actualizando", e);
        }
    }
    
/* --------------------- ELIMINAR --------------------- */ 
    @Override
    public boolean eliminar(int id) {
        final String sql = "DELETE FROM cartelera WHERE id=?";
        try (Connection cx = DatabaseConnection.getConnection();
             PreparedStatement ps = cx.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() == 1;
        } catch (SQLException e) {
            throw new RuntimeException("Error al eliminar", e);
        }
    }

    /* ---------- Utilidad para mapear una fila ---------- */
    private Pelicula mapRow(ResultSet rs) throws SQLException {
        return new Pelicula(
            rs.getInt("id"),
            rs.getString("titulo"),
            rs.getString("director"),
            rs.getInt("anio"),
            rs.getInt("duracion_min"),
            rs.getString("genero")
        );
    }
}
