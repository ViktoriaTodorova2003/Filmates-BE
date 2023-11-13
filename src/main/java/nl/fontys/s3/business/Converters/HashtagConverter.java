package nl.fontys.s3.business.Converters;
import nl.fontys.s3.domain.Hashtag;
import nl.fontys.s3.persistence.entity.HashtagEntity;


public class HashtagConverter {

    public static Hashtag convert(HashtagEntity hashtag)
    {
        return Hashtag.builder()
                .id(hashtag.getId())
                .name(hashtag.getName())
                .build();
    }

    public static HashtagEntity convert(Hashtag hashtag)
    {
        return HashtagEntity.builder()
                .id(hashtag.getId())
                .name(hashtag.getName())
                .build();
    }


}
