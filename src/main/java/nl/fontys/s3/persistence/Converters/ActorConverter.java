package nl.fontys.s3.persistence.Converters;

import nl.fontys.s3.domain.Actor;
import nl.fontys.s3.domain.User;
import nl.fontys.s3.persistence.entity.ActorEntity;
import nl.fontys.s3.persistence.entity.UserEntity;

public class ActorConverter {

    public static Actor convert(ActorEntity actor)
    {
        return Actor.builder()
                .id(actor.getId())
                .name(actor.getName())
                .build();
    }

    public static ActorEntity convert(Actor actor)
    {
        return ActorEntity.builder()
                .id(actor.getId())
                .name(actor.getName())
                .build();
    }
}
