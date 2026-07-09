package ir.movie.service;

import ir.movie.exception.InvalidMovieException;
import ir.movie.exception.MovieNotFoundException;
import ir.movie.model.Movie;
import ir.movie.repository.MovieRepository;

import java.math.BigDecimal;
import java.util.List;

public class MovieService {
    MovieRepository movieRepository = new MovieRepository();

    public Integer register(Movie movie) {
        validation(movie);
        return movieRepository.insert(movie);
    }

    public List<Movie> getAll() {
        return movieRepository.findAll();
    }

    public void update(Movie newMovie) {
        validation(newMovie);

        int rowsAffected = movieRepository.update(newMovie);

        if (rowsAffected == 0) {
            throw new MovieNotFoundException("Couldn't find movie by id: " + newMovie.getId());
        }
    }

    public void delete(int id) {
        int rowsAffected = movieRepository.delete(id);

        if (rowsAffected == 0) {
            throw new MovieNotFoundException("Couldn't find movie by id: " + id);
        }
    }

    private void validation(Movie movie) {
        if (movie.getTitle().isBlank() && movie.getTitle() == null)
            throw new InvalidMovieException("Title Can not be Null or Empty!");
//            throw new IllegalArgumentException("Title Can not be Null or Empty!")
        if (movie.getId() <= 0)
            throw new InvalidMovieException("ID Cannot be Negative!");
//            throw new IllegalArgumentException("ID Cannot be Negative!");
        if (movieRepository.existById(movie.getId()))
            throw new InvalidMovieException("ID Already Exists!");
//            throw new IllegalArgumentException("ID Already Exist!");
        if (movie.getPrice().compareTo(BigDecimal.ZERO) < 0)
            throw new InvalidMovieException("Rental Price Cannot be Negative!");
//            throw new IllegalArgumentException("Rental Price Cannot be Negative!");
        if (movie.getStock() < 0)
            throw new InvalidMovieException("Stock Cannot be Negative!");
//            throw new IllegalArgumentException("Stock Cannot be Negative!");
        if (movie.getDirector().isBlank() && movie.getDirector() == null)
            throw new InvalidMovieException("Director can not be Null or Empty!");
//            throw new IllegalArgumentException("Director Can not be Null or Empty!")
    }
}
