package nl.fontys.s3.controller.RequestsAndResponses;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import nl.fontys.s3.domain.Genre;

import java.util.ArrayList;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CreateMovieRequest {
    @NotNull
    private Long id;
    @NotBlank
    private String title;
    @NotEmpty
    private List<String> actors;
    @NotNull
    private Genre genre;
    @NotEmpty
    private List<String> hashtags;
}
