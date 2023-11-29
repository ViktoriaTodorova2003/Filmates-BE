package nl.fontys.s3.business;



import nl.fontys.s3.business.Converters.MovieConverter;
import nl.fontys.s3.business.Impl.MovieServiceImpl;
import nl.fontys.s3.business.Impl.UserServiceImpl;
import nl.fontys.s3.domain.*;
import nl.fontys.s3.persistence.Interfaces.MovieRepository;
import nl.fontys.s3.persistence.entity.ActorEntity;
import nl.fontys.s3.persistence.entity.HashtagEntity;
import nl.fontys.s3.persistence.entity.MovieEntity;
import org.junit.Before;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertIterableEquals;
import static org.mockito.Mockito.*;

public class MovieServiceImplTest {

    private MovieRepository movieRepository;
    private MovieServiceImpl movieServiceImpl;

    private List<Actor> validActors;
    private List<Hashtag> validHashtags;
    private Actor validActor;
    private Hashtag validHashtag;
    private Long validId = 1L;
    private Movie exampleMovie;

    private ActorEntity validActorEntity;
    private HashtagEntity validHashtagEntity;
    private List<ActorEntity> validActorEntities;
    private List<HashtagEntity> validHashtagEntities;
    private MovieEntity exampleMovieEntity;
    private List<Movie> movies = new ArrayList<>();
    private List<MovieEntity> movieEntities = new ArrayList<>();

    @BeforeEach
    public void setUp() {
        movieRepository = mock(MovieRepository.class);
        movieServiceImpl = new MovieServiceImpl(movieRepository);

        validActors = new ArrayList<>();
        validActor = Actor.builder()
                .id(1L)
                .name("Dove Cameron")
                .build();
        validActors.add(validActor);

        validActorEntities = new ArrayList<>();
        validActorEntity = ActorEntity.builder()
                .id(1L)
                .name("Dove Cameron")
                .build();
        validActorEntities.add(validActorEntity);

        validHashtags = new ArrayList<>();
        validHashtag = Hashtag.builder()
                .id(1L)
                .name("disney")
                .build();
        validHashtags.add(validHashtag);

        validHashtagEntities = new ArrayList<>();
        validHashtagEntity = HashtagEntity.builder()
                .id(1L)
                .name("disney")
                .build();
        validHashtagEntities.add(validHashtagEntity);

        exampleMovie = Movie.builder()
                .id(validId)
                .genre(Genre.valueOf("ACTION"))
                .actors(validActors)
                .hashtags(validHashtags)
                .build();

        exampleMovieEntity = MovieEntity.builder()
                .id(validId)
                .genre(Genre.valueOf("ACTION"))
                .actors(validActorEntities)
                .hashtags(validHashtagEntities)
                .build();

        movies.add(exampleMovie);
        movieEntities.add(exampleMovieEntity);
    }

    @Test
    public void read_getMovieByIdSuccessfully() {
        //arrange
        when(movieRepository.findById(validId)).thenReturn(Optional.of(exampleMovieEntity));
        //when(movieConverter.convert(movieEntity)).thenReturn(exampleUser);

        //act
        Movie actualMovie = movieServiceImpl.getMovieById(validId);

        //assert
        Assertions.assertEquals(validId, actualMovie.getId());
        verify(movieRepository).findById(validId);
    }

    @Test
    public void getAllMovies_ReturnsListOfMovies() {
        //arrange
        when(movieRepository.findAll()).thenReturn(movieEntities);
        //when(movieConverter.convert(userEntity)).thenReturn(exampleUser);

        //act
        List<Movie> actualMovies = movieServiceImpl.getAllMovies();

        //assert
        Assertions.assertEquals(movies.size(), actualMovies.size());
        Assertions.assertEquals(movies.get(0).getId(), actualMovies.get(0).getId());
        verify(movieRepository).findAll();
    }

    @Test
    public void create_CreateMovieSuccessfully() {
        //arrange
        when(movieRepository.save(exampleMovieEntity)).thenReturn(exampleMovieEntity);

        //act
        Movie actualMovie = movieServiceImpl.saveMovie(exampleMovie);

        //assert
        Assertions.assertEquals(validId, actualMovie.getId());
        Assertions.assertEquals(exampleMovie.getId(), actualMovie.getId());
        Assertions.assertEquals(exampleMovie.getTitle(), actualMovie.getTitle());
        Assertions.assertEquals(exampleMovie.getGenre(), actualMovie.getGenre());
        verify(movieRepository).save(exampleMovieEntity);
    }

}
