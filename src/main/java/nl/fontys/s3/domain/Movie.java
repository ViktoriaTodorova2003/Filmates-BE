package nl.fontys.s3.domain;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@Builder
public class Movie {
    private Long id;
    private String title;
    private List<Actor> actors;
    private Genre genre;
    private List<Hashtag> hashtags;
}
