package nl.fontys.s3.business.Impl;

import lombok.AllArgsConstructor;
import nl.fontys.s3.business.Interfaces.ActorService;
import nl.fontys.s3.domain.Actor;
import nl.fontys.s3.business.Converters.ActorConverter;
import nl.fontys.s3.persistence.Interfaces.ActorRepository;
import nl.fontys.s3.persistence.entity.ActorEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@AllArgsConstructor
public class ActorServiceImpl implements ActorService {
    private ActorRepository actorRepository;
    private ActorConverter actorConverter;

    public List<Actor> getAllActors()
    {
       //return actorRepositoryImpl.getAllActors();
        List<Actor> allActors = new ArrayList<>();
        for (ActorEntity entity : actorRepository.findAll())
        {
            allActors.add(actorConverter.convert(entity));
        }
        return allActors;
    }

   public Actor getActorById(Long id)
   {
       //return actorRepositoryImpl.getActorById(id);
       return actorConverter.convert(actorRepository.findById(id).orElse(null));
   }

   public Actor createActor(Actor actor) {
        //return actorRepositoryImpl.createActor(actor);
       return actorConverter.convert(actorRepository.save(actorConverter.convert(actor)));
   }

   public void deleteActorById(Long id)
   {
       //actorRepositoryImpl.deleteActorById(id);
       actorRepository.deleteById(id);
   }

   public List<Actor> getMostPopularActors()
   {
       List<Actor> mostPopularActors = new ArrayList<>();
       for (Long id : actorRepository.findMostPopularActorsIds())
       {
           Optional<ActorEntity> optionalActorEntity = actorRepository.findById(id);
           if (optionalActorEntity.isPresent()) {
               Actor actor = actorConverter.convert(optionalActorEntity.get());
               mostPopularActors.add(actor);
           }
       }
       return mostPopularActors;
       /*List<Actor> mostPopularActors = new ArrayList<>();
       for (ActorEntity actorEntity : actorRepository.findMostPopularActors())
       {
           mostPopularActors.add(actorConverter.convert(actorEntity));
       }
       return mostPopularActors;*/
   }

   /*public Actor updateActor(Actor updatedActor, Long id)
   {
       Actor actor = actorRepository.findById(id).orElse();
       actor.setName(updatedActor.getName());
       return actorRepositoryImpl.createActor(actor);
   }*/


}
