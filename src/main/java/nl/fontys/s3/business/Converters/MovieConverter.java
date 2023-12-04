package nl.fontys.s3.business.Converters;

import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import nl.fontys.s3.domain.Actor;
import nl.fontys.s3.domain.Hashtag;
import nl.fontys.s3.domain.Movie;
import nl.fontys.s3.domain.User;
import nl.fontys.s3.persistence.entity.ActorEntity;
import nl.fontys.s3.persistence.entity.HashtagEntity;
import nl.fontys.s3.persistence.entity.MovieEntity;
import nl.fontys.s3.persistence.entity.UserEntity;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@AllArgsConstructor
@NoArgsConstructor
public class MovieConverter {

    @Autowired
    private ActorConverter actorConverter;
    @Autowired
    private HashtagConverter hashtagConverter;

    public Movie convert(MovieEntity entity)
    {
        List<Actor> domainActors = new ArrayList<>();
        List<Hashtag> domainHashtags = new ArrayList<>();

        for(ActorEntity actorEntity : entity.getActors())
        {
            domainActors.add(actorConverter.convert(actorEntity));
        }

        for(HashtagEntity hashtagEntity : entity.getHashtags())
        {
            domainHashtags.add(hashtagConverter.convert(hashtagEntity));
        }

        return Movie.builder()
                .id(entity.getId())
                .title(entity.getTitle())
                .genre(entity.getGenre())
                .actors(domainActors)
                .hashtags(domainHashtags)
                .build();
    }

    public MovieEntity convert(Movie movie)
    {
        List<ActorEntity> actorEntities = new ArrayList<>();
        List<HashtagEntity> hashtagEntities = new ArrayList<>();

        for(Actor actor : movie.getActors())
        {
            actorEntities.add(actorConverter.convert(actor));
        }

        for(Hashtag hashtag : movie.getHashtags())
        {
            hashtagEntities.add(hashtagConverter.convert(hashtag));
        }

        return MovieEntity.builder()
                .id(movie.getId())
                .title(movie.getTitle())
                .genre(movie.getGenre())
                .actors(actorEntities)
                .hashtags(hashtagEntities)
                .build();
    }


}
