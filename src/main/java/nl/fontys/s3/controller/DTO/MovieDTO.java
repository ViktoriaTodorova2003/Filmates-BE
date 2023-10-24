package nl.fontys.s3.controller.DTO;

import nl.fontys.s3.domain.Genre;

import java.util.ArrayList;
import java.util.List;

public record MovieDTO (
        int id,
        String title,
        List<String> actors,
        Genre genre
) {
}
