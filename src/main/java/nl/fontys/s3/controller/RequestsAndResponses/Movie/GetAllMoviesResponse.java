package nl.fontys.s3.controller.RequestsAndResponses.Movie;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class GetAllMoviesResponse {
    private List<MovieResponse> allMovieResponses;
}
