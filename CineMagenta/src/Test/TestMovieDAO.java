package test;

import dao.MovieDAO;
import model.Movie;

import java.sql.SQLException;
import java.util.List;

public class TestMovieDAO {
    public static void main(String[] args) {
        MovieDAO dao = new MovieDAO();

        try {
            // 1. Insertar una película de prueba
            Movie nueva = new Movie("Matrix", "Lana Wachowski", 1999, 136, "Acción");
            int idGenerado = dao.insert(nueva);
            System.out.println("✅ Película insertada con ID: " + idGenerado);

            // 2. Listar todas las películas en la BD
            List<Movie> lista = dao.listAll();
            System.out.println("🎬 Cartelera actual:");
            for (Movie m : lista) {
                System.out.println(m.getId() + " | " + m.getTitulo() + " | "
                                   + m.getDirector() + " | "
                                   + m.getAnio() + " | "
                                   + m.getDuracion() + " min | "
                                   + m.getGenero());
            }

        } catch (SQLException e) {
            System.err.println("❌ Error al ejecutar prueba: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
