package nl.fontys.s3.business.Interfaces;

import nl.fontys.s3.domain.Movie;

import java.util.List;

public interface MovieService {
    //@Override
    List<Movie> searchMovie(String input);

    List<Movie> getAllMovies();

    Movie getMovieById(Long id);

    Movie saveMovie(Movie movie);

    void deleteMovie(Long id);

    List<Movie> getMostPopularMovies();
}
