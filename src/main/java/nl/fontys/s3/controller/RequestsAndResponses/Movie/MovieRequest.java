package nl.fontys.s3.controller.RequestsAndResponses.Movie;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import nl.fontys.s3.controller.RequestsAndResponses.Actor.ActorRequest;
import nl.fontys.s3.controller.RequestsAndResponses.Hashtag.HashtagRequest;
import nl.fontys.s3.domain.Genre;

import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class MovieRequest {
    @NotNull
    private Long id;
    @NotBlank
    private String title;
    @NotEmpty
    private List<ActorRequest> actors;
    @NotNull
    private Genre genre;
    @NotEmpty
    private List<HashtagRequest> hashtags;
}
