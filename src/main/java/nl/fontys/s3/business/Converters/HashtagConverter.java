package nl.fontys.s3.business.Converters;
import nl.fontys.s3.domain.Hashtag;
import nl.fontys.s3.persistence.entity.HashtagEntity;
import org.springframework.stereotype.Service;


@Service
public class HashtagConverter {

    public Hashtag convert(HashtagEntity hashtag)
    {
        if (hashtag != null){
            return Hashtag.builder()
                    .id(hashtag.getId())
                    .name(hashtag.getName())
                    .build();
        } else {
            return null;
        }

    }

    public HashtagEntity convert(Hashtag hashtag)
    {
        return HashtagEntity.builder()
                .id(hashtag.getId())
                .name(hashtag.getName())
                .build();
    }


}
