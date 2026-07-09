package ir.movie.service;

import ir.movie.model.Movie;
import ir.movie.repository.MovieRepository;

import java.math.BigDecimal;
import java.util.List;

public class MovieService {
    MovieRepository movieRepository = new MovieRepository();

    public Integer register(Movie movie) {
        if (movie.getId() <= 0)
            throw new IllegalArgumentException("Id Cannot be Negative!");
        if (movieRepository.existById(movie.getId()))
            throw new IllegalArgumentException("Id Already Exist!");
        if (movie.getPrice().compareTo(BigDecimal.ZERO) < 0)
            throw new IllegalArgumentException("Rental Price Cannot be Negative!");
        if (movie.getStock() < 0)
            throw new IllegalArgumentException("Stock Cannot be Negative!");

        return movieRepository.insert(movie);
    }

    public List<Movie> getAll() {
        return movieRepository.findAll();
    }
}
