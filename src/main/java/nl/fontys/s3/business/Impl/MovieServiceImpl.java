package nl.fontys.s3.business.Impl;


import lombok.AllArgsConstructor;
import nl.fontys.s3.business.Converters.ActorConverter;
import nl.fontys.s3.business.Converters.MovieConverter;
import nl.fontys.s3.business.Interfaces.MovieService;
import nl.fontys.s3.domain.Actor;
import nl.fontys.s3.domain.Movie;
import nl.fontys.s3.persistence.Interfaces.ActorRepository;
import nl.fontys.s3.persistence.Interfaces.MovieRepository;
import nl.fontys.s3.persistence.entity.MovieEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@AllArgsConstructor
public class MovieServiceImpl implements MovieService {

    private MovieRepository movieRepository;
    private ActorRepository actorRepository;
    private MovieConverter movieConverter;
    private ActorConverter actorConverter;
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

        movie.setId(0L);
        List<Actor> newMovieActors = movie.getActors();

        for (int i = 0; i < newMovieActors.size(); i++) {
            Actor actor = newMovieActors.get(i);
            Actor retrievedActor = actorConverter.convert(actorRepository.findByName(actor.getName()));

            if (retrievedActor != null) {
                // Replace the specific actor in newMovieActors with retrievedActor
                //newMovieActors.set(i, retrievedActor);
                movie.getActors().set(i, retrievedActor);
            }
        }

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

    @Override
    public List<Movie> getMostPopularMovies() {
        List<Movie> mostPopularMovies = new ArrayList<>();
        for (Long id : movieRepository.findPopularMoviesIds(actorRepository.findMostPopularActorsIds())) {
            //Movie newMovie = movieConverter.convert(movieRepository.findById(id).get());
            Optional<MovieEntity> newMovieOptional= movieRepository.findById(id);
            if (newMovieOptional.isPresent())
            {
                Movie newMovie = movieConverter.convert(newMovieOptional.get());
                mostPopularMovies.add(newMovie);
            }

        }
        return mostPopularMovies;
    }
}
