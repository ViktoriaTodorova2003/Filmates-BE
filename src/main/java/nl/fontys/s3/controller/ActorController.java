package nl.fontys.s3.controller;


import jakarta.validation.Valid;
import nl.fontys.s3.business.Interfaces.ActorService;
import nl.fontys.s3.controller.Converters.ActorConverter;
import nl.fontys.s3.controller.Converters.MovieConverter;
import nl.fontys.s3.controller.RequestsAndResponses.Actor.ActorRequest;
import nl.fontys.s3.controller.RequestsAndResponses.Actor.ActorResponse;
import nl.fontys.s3.controller.RequestsAndResponses.Actor.PopularActorsResponse;
import nl.fontys.s3.controller.RequestsAndResponses.Movie.GetMoviesResponse;
import nl.fontys.s3.controller.RequestsAndResponses.Movie.MovieResponse;
import nl.fontys.s3.domain.Actor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/actor")
public class ActorController {


    private ActorService actorService;
    @Autowired
    public ActorController (ActorService actorService)
    {
        this.actorService = actorService;
    }

    @PostMapping()
    public ResponseEntity<ActorResponse> createActor(@RequestBody @Valid ActorRequest request)
    {
       Actor newActor = actorService.createActor(ActorConverter.mapRequestToActor(request));
        return ResponseEntity.status(HttpStatus.CREATED).body(ActorConverter.mapActorToResponse(newActor));
    }

    @DeleteMapping("{id}")
    public ResponseEntity<Void> deleteActor(@PathVariable Long id)
    {
       actorService.deleteActorById(id);
       return ResponseEntity.noContent().build();
    }

    //TODO refactor this return and add GetAll()


    @GetMapping("{id}")
    public ActorResponse getActor(@PathVariable Long id)
    {
        return ActorConverter.mapActorToResponse(actorService.getActorById(id));
    }

    //TODO finish
    @GetMapping("/popular")
    public  ResponseEntity<PopularActorsResponse> getMostPopularActors()
    {
        List<ActorResponse> response = ActorConverter.mapListActorToResponse(actorService.getMostPopularActors());
        PopularActorsResponse popularActorsResponse = PopularActorsResponse.builder()
                .allPopularActorsResponse(response)
                .build();
        return ResponseEntity.ok(popularActorsResponse);
    }


    /*@PutMapping()
    public ResponseEntity<ActorResponse> updateActor(@RequestBody @Valid CreateActorRequest request, @PathVariable Long id)
    {
        Actor updatedActor = actorService.updateActor(ActorConverter.mapRequestToActor(request), id);
        return ResponseEntity.status(HttpStatus.CREATED).body(ActorConverter.mapActorToResponse(updatedActor));
    }*/


}
