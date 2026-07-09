package ir.movie;

import ir.movie.model.Movie;
import ir.movie.service.MovieService;

import java.math.BigDecimal;

public class MainApp {
    static void main() {
        MovieService movieService = new MovieService();

//        movieService.register(new Movie(
//                1, "Interstellar", "Nolan", "Si-Fi", new BigDecimal("30.5"), 10
//        ));


//        movieService.register(new Movie(
//                2, "God Father" , "IDK", "Drama", new BigDecimal("45.9"), 5
//        ));

        movieService.getAll().forEach(System.out::println);
    }
}
