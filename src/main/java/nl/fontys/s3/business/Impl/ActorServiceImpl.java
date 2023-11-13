package nl.fontys.s3.business.Impl;

import lombok.AllArgsConstructor;
import nl.fontys.s3.domain.Actor;
import nl.fontys.s3.persistence.Impl.ActorRepositoryImpl;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@AllArgsConstructor
public class ActorServiceImpl {
    private ActorRepositoryImpl actorRepositoryImpl;

    public List<Actor> getAllActors()
    {
       return actorRepositoryImpl.getAllActors();
    }

   public Actor getActorById(Long id)
   {
     return actorRepositoryImpl.getActorById(id);
   }

   public Actor createActor(Actor actor) {
        return actorRepositoryImpl.createActor(actor);
   }

   public void deleteActorById(Long id)
   {
       actorRepositoryImpl.deleteActorById(id);
   }

   public Actor updateActor(Actor updatedActor, Long id)
   {
       Actor actor = actorRepositoryImpl.getActorById(id);
       actor.setName(updatedActor.getName());
       return actorRepositoryImpl.createActor(actor);
   }


}
