package nl.fontys.s3.controller.DTO;

import nl.fontys.s3.domain.Movie;
import nl.fontys.s3.domain.User;
import org.springframework.stereotype.Service;

import java.util.function.Function;
import java.util.stream.Collectors;

@Service
public class MovieDTOMapper /*implements Function<Movie, MovieDTO>*/ {
    /*@Override
    public MovieDTO apply(Movie movie){
        return new MovieDTO(
                movie.getId(),
                movie.getTitle(),
                movie.getActors(),
                movie.getGenre()
        );
    }*/
}
