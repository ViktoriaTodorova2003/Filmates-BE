package nl.fontys.s3.business;

import nl.fontys.s3.business.Converters.ActorConverter;
import nl.fontys.s3.business.Impl.ActorServiceImpl;
import nl.fontys.s3.domain.Actor;
import nl.fontys.s3.domain.User;
import nl.fontys.s3.persistence.Interfaces.ActorRepository;
import nl.fontys.s3.persistence.entity.ActorEntity;
import nl.fontys.s3.persistence.entity.UserEntity;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static org.mockito.Mockito.*;

public class ActorServiceImplTest {

    ActorRepository actorRepository = mock(ActorRepository.class);
    ActorConverter actorConverter = mock(ActorConverter.class);
    ActorServiceImpl actorServiceImpl = new ActorServiceImpl(actorRepository, actorConverter);
    private final Long validId = 1L;
    private final String validName = "Dove Cameron";
    private List<Actor> allActors = new ArrayList<>();
    private List<Long> mostPopularActorsIds = new ArrayList<>();
    private List<Actor> actualMostPopularActors = new ArrayList<>();
    private List<ActorEntity> allActorEntities = new ArrayList<>();
    private final Actor exampleActor = Actor.builder()
            .id(validId)
            .name(validName)
            .build();
    private final ActorEntity actorEntity = ActorEntity.builder()
            .id(validId)
            .name(validName)
            .build();

    @Test
    public void get_MostPopularActors() {
        //arrange
        mostPopularActorsIds.add(exampleActor.getId());
        actualMostPopularActors.add(exampleActor);
        when(actorRepository.findMostPopularActorsIds()).thenReturn(mostPopularActorsIds);
        when(actorRepository.findById(validId)).thenReturn(Optional.of(actorEntity));
        when(actorConverter.convert(actorEntity)).thenReturn(exampleActor);

        //act
        List<Actor> expectedMostPopularActors = actorServiceImpl.getMostPopularActors();

        //assert
        Assertions.assertEquals(expectedMostPopularActors.size(), actualMostPopularActors.size());
        Assertions.assertEquals(expectedMostPopularActors.get(0).getId(), actualMostPopularActors.get(0).getId());
        Assertions.assertEquals(expectedMostPopularActors.get(0).getName(), actualMostPopularActors.get(0).getName());
        verify(actorRepository).findMostPopularActorsIds();
        verify(actorRepository).findById(validId);


    }

    @Test
    public void read_getActorByIdSuccessfully() {
        //arrange
        when(actorRepository.findById(validId)).thenReturn(Optional.of(actorEntity));
        when(actorConverter.convert(actorEntity)).thenReturn(exampleActor);

        //act
        Actor actualActor = actorServiceImpl.getActorById(validId);

        //assert
        Assertions.assertEquals(validId, actualActor.getId());
        Assertions.assertEquals(validName, actualActor.getName());
        verify(actorRepository).findById(validId);
    }

    @Test
    public void getAllActors_ReturnsListOfActors() {
        //arrange
        allActors.add(exampleActor);
        allActorEntities.add(actorEntity);
        when(actorRepository.findAll()).thenReturn(allActorEntities);
        when(actorConverter.convert(actorEntity)).thenReturn(exampleActor);

        //act
        List<Actor> actualActors = actorServiceImpl.getAllActors();

        //assert
        Assertions.assertEquals(allActors.size(), actualActors.size());
        Assertions.assertEquals(allActors.get(0).getId(), actualActors.get(0).getId());
        Assertions.assertEquals(allActors.get(0).getName(), actualActors.get(0).getName());
        verify(actorRepository).findAll();
    }

    @Test
    public void create_CreateActorSuccessfully() {
        //arrange
        when(actorRepository.save(actorEntity)).thenReturn(actorEntity);
        when(actorConverter.convert(exampleActor)).thenReturn(actorEntity);
        when(actorConverter.convert(actorEntity)).thenReturn(exampleActor);

        //act
        Actor actualActor = actorServiceImpl.createActor(exampleActor);

        //assert
        Assertions.assertEquals(validId, actualActor.getId());
        Assertions.assertEquals(exampleActor.getId(), actualActor.getId());
        Assertions.assertEquals(exampleActor.getName(), actualActor.getName());
        verify(actorRepository).save(actorEntity);
    }

    @Test
    public void delete_DeleteActorSuccessfully()
    {
        //arrange
        Long actorIdToDelete = 1L;

        //act
        actorServiceImpl.deleteActorById(actorIdToDelete);

        //assert
        verify(actorRepository).deleteById(actorIdToDelete);
    }
}
