package nl.fontys.s3.controller.Converters;

import nl.fontys.s3.controller.RequestsAndResponses.Actor.ActorRequest;
import nl.fontys.s3.controller.RequestsAndResponses.Actor.ActorResponse;
import nl.fontys.s3.controller.RequestsAndResponses.Movie.MovieResponse;
import nl.fontys.s3.domain.Actor;
import nl.fontys.s3.domain.Movie;

import java.util.ArrayList;
import java.util.List;

public class ActorConverter {

    public static Actor mapRequestToActor(ActorRequest request)
    {
        return Actor.builder()
                .id(request.getId())
                .name(request.getName())
                .build();
    }

    public static ActorResponse mapActorToResponse(Actor actor)
    {
        return ActorResponse.builder()
                .id(actor.getId())
                .name(actor.getName())
                .build();
    }

    public static List<ActorResponse> mapListActorToResponse(List<Actor> actors)
    {
        List<ActorResponse> responseList = new ArrayList<>();
        for( Actor actor : actors)
        {
            responseList.add(mapActorToResponse(actor));
        }
        return responseList;
    }

}
