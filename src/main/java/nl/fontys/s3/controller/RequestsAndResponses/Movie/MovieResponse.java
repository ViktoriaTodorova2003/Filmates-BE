package nl.fontys.s3.controller.RequestsAndResponses.Movie;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import nl.fontys.s3.controller.RequestsAndResponses.Actor.ActorResponse;
import nl.fontys.s3.controller.RequestsAndResponses.Hashtag.HashtagResponse;
import nl.fontys.s3.domain.Genre;

import java.util.List;

@Data
@Builder
public class MovieResponse {
    private Long id;
    private String title;
    private List<ActorResponse> actors;
    private Genre genre;
    private List<HashtagResponse> hashtags;
}
