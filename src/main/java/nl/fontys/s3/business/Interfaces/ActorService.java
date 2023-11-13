package nl.fontys.s3.business.Interfaces;

import nl.fontys.s3.controller.DTO.MovieDTO;
import nl.fontys.s3.controller.RequestsAndResponses.CreateMovieRequest;
import nl.fontys.s3.domain.Actor;
import nl.fontys.s3.domain.Genre;
import nl.fontys.s3.domain.Movie;

import java.util.List;
import java.util.Optional;

public interface ActorService {
    public List<Actor> getAllActors();
    public Actor getActorById(Long id);
    public Actor createActor(Actor actor);
    public void deleteActorById(Long id);
    //public Actor updateActor(Actor updatedActor, Long id);
}
