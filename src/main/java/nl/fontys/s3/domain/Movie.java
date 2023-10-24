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
    private int id;
    private String title;
    private List<String> actors = new ArrayList<>();
    private Genre genre;
    private List<String> hashtags = new ArrayList<>();
}
