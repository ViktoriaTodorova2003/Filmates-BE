package nl.fontys.s3.persistence.Impl;

import lombok.Getter;
import nl.fontys.s3.domain.Genre;
import nl.fontys.s3.domain.Movie;
import nl.fontys.s3.persistence.Interfaces.MovieRepo;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Repository
@Getter
public class MovieRepoImpl implements MovieRepo {

    /*private List<Movie> movieList;
    //KOMENTAR
    public MovieRepoImpl() {

        movieList = new ArrayList<>();

        List<String> movieOneActors = Arrays.asList(new String[]{"Angelina Jolie", "Al Pacino"});
        List<String> movieOneHashtags = Arrays.asList(new String[]{"blue", "Earth"});
        List<String> movieTwoActors = Arrays.asList(new String[]{"Blake Lively", "Brat Pitt"});
        List<String> movieTwoHashtags = Arrays.asList(new String[]{"pink", "girls"});
        List<String> movieThreeActors = Arrays.asList(new String[]{"Cameron Diaz", "Cillian Murphy"});
        List<String> movieThreeHashtags = Arrays.asList(new String[]{"race", "boyish"});

        Movie movie1 = Movie.builder()
                .id(1L)
                .title("Avatar")
                .genre(Genre.ACTION)
                .actors(movieOneActors)
                .hashtags(movieOneHashtags).build();

        Movie movie2 = Movie.builder()
                .id(2)
                .title("Barbie")
                .genre(Genre.DRAMA)
                .actors(movieTwoActors)
                .hashtags(movieTwoHashtags).build();

        Movie movie3 = Movie.builder()
                .id(3)
                .title("Cars")
                .genre(Genre.ACTION)
                .actors(movieThreeActors)
                .hashtags(movieThreeHashtags).build();

        movieList.addAll(Arrays.asList(movie1,movie2,movie3));
    }

    @Override
    public List<Movie> getAllMovies() {
        return movieList;
    }


    @Override
    public Movie getMovieById(Integer id){
        for (Movie movie: movieList)
        {
            if (id.equals(movie.getId()))
            {
                return movie;
            }
        }
        return null;
    }

    *//*public void addMovie(int id, String title, List<String> actors, Genre genre, List<String> hashtags){
        Movie newMovie = Movie.builder().id(id).title(title).actors(actors).genre(genre).hashtags(hashtags).build();
        movieList.add(newMovie);
    }*//*

    @Override
    public Movie addMovie(Movie newMovie) {
        movieList.add(newMovie);
        return newMovie;
    }

    @Override
    public boolean deleteMovieById(Integer id){
        boolean isDeleted = false;
        for (Movie movie: movieList) {
            if(id.equals(movie.getId())) {
                movieList.remove(movie);
                isDeleted = true;
                return isDeleted;
            }
        }
        return isDeleted;
    }

    @Override
    public void editMovie(int id, String newTitle, List<String> newActors, Genre newGenre, List<String> newHashtags){
        this.deleteMovieById(id);
        Movie editedMovie = Movie.builder().id(id).title(newTitle).actors(newActors).genre(newGenre).hashtags(newHashtags).build();
    }


    @Override
    public List<Movie> searchBar(String input){
        List<Movie> results = new ArrayList<>();
        for (Movie movie : movieList) {
            if(movie.getTitle().toLowerCase().contains(input.toLowerCase())){
                results.add(movie);
            }
        }
        return results;
    }*/
}


