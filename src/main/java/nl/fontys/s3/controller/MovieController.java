package nl.fontys.s3.controller;

import jakarta.annotation.security.RolesAllowed;
import jakarta.validation.Valid;
import nl.fontys.s3.business.Interfaces.MovieService;
import nl.fontys.s3.controller.Converters.ActorConverter;
import nl.fontys.s3.controller.Converters.MovieConverter;
import nl.fontys.s3.controller.RequestsAndResponses.Actor.ActorResponse;
import nl.fontys.s3.controller.RequestsAndResponses.Actor.PopularActorsResponse;
import nl.fontys.s3.controller.RequestsAndResponses.Movie.GetMoviesResponse;
import nl.fontys.s3.controller.RequestsAndResponses.Movie.MovieRequest;
import nl.fontys.s3.controller.RequestsAndResponses.Movie.MovieResponse;
import nl.fontys.s3.domain.Movie;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/movie")
public class MovieController {


    private final MovieService movieService;

    @Autowired
    public MovieController(MovieService movieService) { this.movieService = movieService; }

    @RolesAllowed({"CLIENT", "ADMIN"})
    @GetMapping()
    public ResponseEntity<GetMoviesResponse> getAllMovies() {
        //return movieServiceOld.getAllMovies();
        List<MovieResponse> response = MovieConverter.mapListMovietoResponse(movieService.getAllMovies());
        return ResponseEntity.ok(GetMoviesResponse.builder().allMovieResponses(response).build());
    }

    //TODO refactor searchbar
    @RolesAllowed({"CLIENT", "ADMIN"})
    @GetMapping("/search")
    public ResponseEntity<GetMoviesResponse> searchBar(@RequestParam("input") String input) {
        List<MovieResponse> response = MovieConverter.mapListMovietoResponse(movieService.searchMovie(input));
        return ResponseEntity.ok(GetMoviesResponse.builder().allMovieResponses(response).build());
    }

    @GetMapping("{id}")
    public MovieResponse getMovie(@PathVariable(value = "id") final Long id)
    {
        //return movieServiceOld.getMovie(id);
        return MovieConverter.mapMovieToResponse(movieService.getMovieById(id));
    }

    @RolesAllowed({"ADMIN"})
    @DeleteMapping("{id}")
    public ResponseEntity<Void> deleteMovie(@PathVariable(value = "id") final Long id)
    {
        //return movieServiceOld.deleteMovie(id);
        movieService.deleteMovie(id);
        return ResponseEntity.noContent().build();
    }

    @RolesAllowed({"CLIENT", "ADMIN"})
    @PostMapping()
    public ResponseEntity<MovieResponse> createMovie(@RequestBody @Valid MovieRequest request) {
        /*Movie createdMovie = movieServiceOld.createMovie(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdMovie);*/
        Movie newMovie = movieService.saveMovie(MovieConverter.mapRequestToMovie(request));
        return ResponseEntity.status(HttpStatus.CREATED).body(MovieConverter.mapMovieToResponse(newMovie));
    }

    @GetMapping("/popular")
    public  ResponseEntity<GetMoviesResponse> getMostPopularMovies()
    {
        List<MovieResponse> response = MovieConverter.mapListMovietoResponse(movieService.getMostPopularMovies());
        GetMoviesResponse popularMoviesResponse = GetMoviesResponse.builder()
                .allMovieResponses(response)
                .build();
        return ResponseEntity.ok(popularMoviesResponse);
    }
}
