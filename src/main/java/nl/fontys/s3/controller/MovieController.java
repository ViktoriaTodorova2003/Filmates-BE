package nl.fontys.s3.controller;

import jakarta.validation.Valid;
import nl.fontys.s3.business.Interfaces.MovieService;
import nl.fontys.s3.controller.DTO.MovieDTO;
import nl.fontys.s3.controller.RequestsAndResponses.CreateMovieRequest;
import nl.fontys.s3.domain.Movie;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/movie")
public class MovieController {

    private MovieService movieService;

    @Autowired
    public MovieController(MovieService movieService) { this.movieService = movieService; }

    @GetMapping()
    public List<Movie> getAllMovies() {
        return movieService.getAllMovies();
    }

    @GetMapping("/search")
    public List<Movie> searchBar(@RequestParam("input") String input) {
        return movieService.searchBar(input);
    }

    @GetMapping("{id}")
    public MovieDTO getMovie(@PathVariable(value = "id") final int id)
    {
        return movieService.getMovie(id);
    }

    @DeleteMapping("{id}")
    public boolean deleteMovie(@PathVariable(value = "id") final int id)
    {
        return movieService.deleteMovie(id);
    }

    @PostMapping()
    public ResponseEntity<Movie> createMovie(@RequestBody @Valid CreateMovieRequest request) {
        Movie createdMovie = movieService.createMovie(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdMovie);
    }
}
