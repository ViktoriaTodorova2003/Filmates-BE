package nl.fontys.s3.business.Impl;

import nl.fontys.s3.business.Interfaces.MovieServiceOld;
import nl.fontys.s3.controller.DTO.MovieDTO;
import nl.fontys.s3.controller.DTO.MovieDTOMapper;
import nl.fontys.s3.controller.RequestsAndResponses.CreateMovieRequest;
import nl.fontys.s3.domain.Genre;
import nl.fontys.s3.domain.Movie;
import nl.fontys.s3.persistence.Impl.MovieRepoImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MovieServiceImplOld implements MovieServiceOld {

    /*private MovieRepoImpl movieRepo;
    private final MovieDTOMapper movieDTOMapper;

    @Autowired
    public MovieServiceImplOld(MovieRepoImpl movieRepo, @Autowired(required = false) MovieDTOMapper movvieDTOMapper)
    {
        this.movieRepo = movieRepo;
        this.movieDTOMapper = movvieDTOMapper;
    }

    @Override
    public List<Movie> getAllMovies(){
        return movieRepo.getAllMovies();
    }

    @Override
    public MovieDTO getMovie(Integer id) {
        Movie movie = movieRepo.getMovieById(id);
        if (movie != null) {
            return movieDTOMapper.apply(movie);
        } else {
            return null;
        }
    }*/

    /*public void addMovie(int id, String title, List<String> actors, Genre genre, List<String> hashtags){
        movieRepo.addMovie(id, title, actors, genre, hashtags);
    }*/

    /*@Override
    public Movie createMovie(CreateMovieRequest request) {

        Movie newMovie = Movie.builder()
                .id(request.getId())
                .title(request.getTitle())
                .actors(request.getActors())
                .genre(request.getGenre())
                .hashtags(request.getHashtags())
                .build();

        movieRepo.addMovie(newMovie);
        return newMovie;
    }

    @Override
    public boolean deleteMovie(Integer id){
        return movieRepo.deleteMovieById(id);
    }

    @Override
    public void editMovie(int id, String newTitle, List<String> newActors, Genre newGenre, List<String> newHashtags){
        this.movieRepo.editMovie(id, newTitle, newActors, newGenre, newHashtags);
    }

    @Override
    public List<Movie> searchBar(String input) {
        return movieRepo.searchBar(input);
    }

    @Override
    public String toString (Movie movie) {
        return movie.getTitle() + movie.getGenre() + movie.getActors() + movie.getHashtags();
    }*/
}
