package nl.fontys.s3.business.Impl;


import lombok.AllArgsConstructor;
import nl.fontys.s3.business.Converters.MovieConverter;
import nl.fontys.s3.business.Interfaces.MovieService;
import nl.fontys.s3.domain.Movie;
import nl.fontys.s3.persistence.Interfaces.MovieRepository;
import nl.fontys.s3.persistence.entity.MovieEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@AllArgsConstructor
public class MovieServiceImpl implements MovieService {

    private MovieRepository movieRepository;
    private MovieConverter movieConverter;
    //@Override
    @Override
    public List<Movie> getAllMovies()
    {
        List<Movie> allMovies = new ArrayList<>();
        for (MovieEntity entity : movieRepository.findAll())
        {
            allMovies.add(movieConverter.convert(entity));
        }
        return allMovies;
    }

    @Override
    public Movie getMovieById(Long id)
    {
        return movieConverter.convert(movieRepository.findById(id).orElse(null));
    }

    @Override
    public Movie saveMovie(Movie movie) {

        return movieConverter.convert(movieRepository.save(movieConverter.convert(movie)));
    }

    @Override
    public void deleteMovie(Long id)
    {
        movieRepository.deleteById(id);
    }

    @Override
    public List<Movie> searchMovie(String input) {
        List<Movie> searchResults = new ArrayList<>();

        // You can customize the search logic based on your requirements
        for (MovieEntity entity : movieRepository.findByTitleContainingIgnoreCase(input)) {
            searchResults.add(movieConverter.convert(entity));
        }

        return searchResults;
    }
}
