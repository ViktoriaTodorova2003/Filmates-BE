package nl.fontys.s3.business.Impl;

import lombok.AllArgsConstructor;
import nl.fontys.s3.business.Interfaces.ActorService;
import nl.fontys.s3.domain.Actor;
import nl.fontys.s3.persistence.Converters.ActorConverter;
import nl.fontys.s3.persistence.Impl.ActorRepositoryImpl;
import nl.fontys.s3.persistence.Interfaces.ActorRepository;
import nl.fontys.s3.persistence.entity.ActorEntity;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@AllArgsConstructor
public class ActorServiceImpl implements ActorService {
    private ActorRepository actorRepository;

    public List<Actor> getAllActors()
    {
       //return actorRepositoryImpl.getAllActors();
        List<Actor> allActors = new ArrayList<>();
        for (ActorEntity entity : actorRepository.findAll())
        {
            allActors.add(ActorConverter.convert(entity));
        }
        return allActors;
    }

   public Actor getActorById(Long id)
   {
       //return actorRepositoryImpl.getActorById(id);
       return ActorConverter.convert(actorRepository.findById(id).orElse(null));
   }

   public Actor createActor(Actor actor) {
        //return actorRepositoryImpl.createActor(actor);
       return ActorConverter.convert(actorRepository.save(ActorConverter.convert(actor)));
   }

   public void deleteActorById(Long id)
   {
       //actorRepositoryImpl.deleteActorById(id);
       actorRepository.deleteById(id);
   }

   /*public Actor updateActor(Actor updatedActor, Long id)
   {
       Actor actor = actorRepository.findById(id).orElse();
       actor.setName(updatedActor.getName());
       return actorRepositoryImpl.createActor(actor);
   }*/


}
