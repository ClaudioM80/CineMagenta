package dao;

import model.Movie;
import util.DatabaseConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MovieDAO {

    // Método para insertar película
    public int insert(Movie m) throws SQLException {
        String sql = "INSERT INTO Cartelera(titulo, director, anio, duracion, genero) VALUES(?,?,?,?,?)";
        try (Connection c = DatabaseConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, m.getTitulo());
            ps.setString(2, m.getDirector());
            ps.setInt(3, m.getAnio());
            ps.setInt(4, m.getDuracion());
            ps.setString(5, m.getGenero());

            ps.executeUpdate();

            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    return rs.getInt(1);
                }
            }
        }
        return -1;
    }

    // Método para listar todas las películas
    public List<Movie> listAll() throws SQLException {
        List<Movie> lista = new ArrayList<>();
        String sql = "SELECT * FROM Cartelera";
        try (Connection c = DatabaseConnection.getConnection();
             Statement st = c.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                Movie m = new Movie();
                m.setId(rs.getInt("id"));
                m.setTitulo(rs.getString("titulo"));
                m.setDirector(rs.getString("director"));
                m.setAnio(rs.getInt("anio"));
                m.setDuracion(rs.getInt("duracion"));
                m.setGenero(rs.getString("genero"));
                lista.add(m);
            }
        }
        return lista;
    }
}
