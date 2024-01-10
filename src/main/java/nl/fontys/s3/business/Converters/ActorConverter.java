package nl.fontys.s3.business.Converters;

import nl.fontys.s3.domain.Actor;
import nl.fontys.s3.domain.User;
import nl.fontys.s3.persistence.entity.ActorEntity;
import nl.fontys.s3.persistence.entity.UserEntity;
import org.springframework.stereotype.Service;

@Service
public class ActorConverter {

    public Actor convert(ActorEntity actor)
    {
        return Actor.builder()
                .id(actor.getId())
                .name(actor.getName())
                .build();
    }

    public ActorEntity convert(Actor actor)
    {
        return ActorEntity.builder()
                .id(actor.getId())
                .name(actor.getName())
                .build();
    }
}
