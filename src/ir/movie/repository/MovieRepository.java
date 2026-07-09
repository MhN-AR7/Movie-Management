package ir.movie.repository;

import ir.movie.exception.DatabaseRepositoryException;
import ir.movie.exception.MovieNotFoundException;
import ir.movie.model.Movie;
import ir.movie.util.DatabaseConfig;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class MovieRepository {
    public Integer insert(Movie movie) {
        String query = "INSERT INTO movies VALUES (?,?,?,?,?,?) RETURNING id";
        try (
                Connection connection = DatabaseConfig.getConnection();
                PreparedStatement ps = connection.prepareStatement(query)
        ) {
            ps.setInt(1, movie.getId());
            ps.setString(2, movie.getTitle());
            ps.setString(3, movie.getDirector());
            ps.setString(4, movie.getGenre());
            ps.setBigDecimal(5, movie.getPrice());
            ps.setInt(6, movie.getStock());

            ResultSet rs = ps.executeQuery();
            if (rs.next()) return rs.getInt("id");

            return 0;
        } catch (SQLException e) {
            throw new DatabaseRepositoryException("Insertion to Database Failed!");
        }
    }

    public boolean existById(Integer id) {
        String query = "SELECT * FROM movies WHERE id = ?";
        try (
                Connection connection = DatabaseConfig.getConnection();
                PreparedStatement ps = connection.prepareStatement(query)
        ) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            return rs.next();
        } catch (SQLException e) {
            throw new DatabaseRepositoryException("Exist Id in Database Failed!");
        }
    }

    public List<Movie> findAll() {
        String query = "SELECT * FROM movies";
        try (
                Connection connection = DatabaseConfig.getConnection();
                PreparedStatement ps = connection.prepareStatement(query);
                ResultSet rs = ps.executeQuery()
        ) {
            List<Movie> movies = new ArrayList<>();
            while (rs.next()) {
                movies.add(new Movie(
                        rs.getInt(1),
                        rs.getString(2),
                        rs.getString(3),
                        rs.getString(4),
                        rs.getBigDecimal(5),
                        rs.getInt(6)
                ));
            }

            return movies;
        } catch (SQLException e) {
            throw new DatabaseRepositoryException("Find All in Database Failed!");
        }
    }

    public Movie findById(int id) {
        try (
                Connection connection = DatabaseConfig.getConnection();
                PreparedStatement ps = connection.prepareStatement("SELECT * FROM movies WHERE id = ?")
        ) {
            ps.setInt(1, id);

            try(ResultSet rs = ps.executeQuery()){
                if (rs.next()){
                    return new Movie(rs.getInt(1),
                            rs.getString(2),
                            rs.getString(3),
                            rs.getString(4),
                            rs.getBigDecimal(5),
                            rs.getInt(6));
                } else {
                    throw new MovieNotFoundException("Couldn't find movie with id: " + id);
                }
            }

        } catch (SQLException e) {
            throw new DatabaseRepositoryException("Find by id query failed!" + e.getMessage());
        }
    }


}
