package nl.fontys.s3.controller.Converters;

import nl.fontys.s3.controller.RequestsAndResponses.Actor.CreateActorRequest;
import nl.fontys.s3.controller.RequestsAndResponses.Actor.ActorResponse;
import nl.fontys.s3.domain.Actor;

public class ActorConverter {

    public static Actor mapRequestToActor(CreateActorRequest request)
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

}
