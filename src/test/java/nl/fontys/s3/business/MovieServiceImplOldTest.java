package nl.fontys.s3.business;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.mockito.Mockito.mock;

public class MovieServiceImplOldTest {

    /*private MovieRepoImpl movieRepoMock;
    private MovieDTOMapper movieDTOMapper;
    private MovieServiceImplOld movieService;
    //MovieService movieService = new MovieService(new MovieRepo());

    @BeforeEach
    public void setup(){
        movieRepoMock = mock(MovieRepoImpl.class);
        movieDTOMapper = new MovieDTOMapper();
        movieService = new MovieServiceImplOld(movieRepoMock, movieDTOMapper);

        List<String> movieOneActors = Arrays.asList(new String[]{"Angelina Jolie", "Al Pacino"});
        List<String> movieOneHashtags = Arrays.asList(new String[]{"blue", "Earth"});
        Movie movie1 = Movie.builder()
                .id(1)
                .title("Avatar")
                .genre(Genre.ACTION)
                .actors(movieOneActors)
                .hashtags(movieOneHashtags).build();

        when(movieRepoMock.getMovieById(1)).thenReturn(movie1);
        when(movieRepoMock.getMovieById(999)).thenReturn(null);
    }


    @Test
    void ReturnMovie_ShouldReturnMovieWithMatchingId() {
        int expectedId = 1;
        MovieDTO actualMovie = movieService.getMovie(expectedId);
        actualMovie = movieService.getMovie(expectedId);
        assertEquals(expectedId, actualMovie.id());
    }

    @Test
    void ReturnMovie_ShouldReturnNull_WhenIdNotFound() {
        int id = 999;
        MovieDTO actualMovie = movieService.getMovie(id);
        assertNull(actualMovie);
    }*/
}
