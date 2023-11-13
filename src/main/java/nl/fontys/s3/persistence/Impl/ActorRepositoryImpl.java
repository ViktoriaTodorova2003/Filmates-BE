package nl.fontys.s3.persistence.Impl;

import nl.fontys.s3.persistence.Interfaces.ActorRepository;
import org.springframework.stereotype.Repository;

@Repository
public class ActorRepositoryImpl {

    private ActorRepository actorRepository;
    /*public List<Actor> getAllActors() {
        List<Actor> allActors = new ArrayList<>();
        for (ActorEntity entity : actorRepository.findAll())
        {
            allActors.add(ActorConverter.convert(entity));
        }
        return allActors;
    }*/

    /*public Actor getActorById(Long id)
    {
        return ActorConverter.convert(actorRepository.findById(id).orElse(null));
    }*/

    /*public Actor createActor(Actor actor)
    {
        return ActorConverter.convert(actorRepository.save(ActorConverter.convert(actor)));
    }*/

    /*public void deleteActorById(Long id)
    {
        actorRepository.deleteById(id);
    }*/



}
