package nl.fontys.s3.controller.Converters;
import nl.fontys.s3.controller.RequestsAndResponses.Actor.ActorRequest;
import nl.fontys.s3.controller.RequestsAndResponses.Actor.ActorResponse;
import nl.fontys.s3.controller.RequestsAndResponses.Hashtag.HashtagRequest;
import nl.fontys.s3.controller.RequestsAndResponses.Hashtag.HashtagResponse;
import nl.fontys.s3.controller.RequestsAndResponses.Movie.MovieRequest;
import nl.fontys.s3.controller.RequestsAndResponses.Movie.MovieResponse;
import nl.fontys.s3.controller.RequestsAndResponses.User.UserResponse;
import nl.fontys.s3.domain.Actor;
import nl.fontys.s3.domain.Hashtag;
import nl.fontys.s3.domain.Movie;
import nl.fontys.s3.domain.User;

import java.util.ArrayList;
import java.util.List;

public class MovieConverter {
    public static MovieResponse mapMovieToResponse(Movie movie)
    {
        List<ActorResponse> actorResponses = new ArrayList<>();
        List<HashtagResponse> hashtagResponses = new ArrayList<>();

        for(Actor actor : movie.getActors())
        {
            actorResponses.add(ActorConverter.mapActorToResponse(actor));
        }

        for(Hashtag hashtag : movie.getHashtags())
        {
            hashtagResponses.add(HashtagConverter.mapHashtagToResponse(hashtag));
        }

        return MovieResponse.builder()
                .id(movie.getId())
                .title(movie.getTitle())
                .genre(movie.getGenre())
                .actors(actorResponses)
                .hashtags(hashtagResponses)
                .build();
    }

    public static Movie mapRequestToMovie(MovieRequest request)
    {

        List<Actor> actors = new ArrayList<>();
        List<Hashtag> hashtags = new ArrayList<>();

        for(ActorRequest actorRequest : request.getActors())
        {
            actors.add(ActorConverter.mapRequestToActor(actorRequest));
        }

        for(HashtagRequest hashtagRequest : request.getHashtags())
        {
            hashtags.add(HashtagConverter.mapRequestToHashtag(hashtagRequest));
        }

        return Movie.builder()
                .id(request.getId())
                .title(request.getTitle())
                .genre(request.getGenre())
                .actors(actors)
                .hashtags(hashtags)
                .build();
    }

    public static List<MovieResponse> mapListMovietoResponse(List<Movie> movies)
    {
        List<MovieResponse> responseList = new ArrayList<>();
        for( Movie movie : movies)
        {
            responseList.add(mapMovieToResponse(movie));
        }
        return responseList;
    }

}
