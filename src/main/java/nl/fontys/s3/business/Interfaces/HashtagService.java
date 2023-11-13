package nl.fontys.s3.business.Interfaces;

import nl.fontys.s3.domain.Hashtag;

import java.util.List;

public interface HashtagService {
    List<Hashtag> getAllHashtags();

    Hashtag getHashtagById(Long id);

    Hashtag createHashtag(Hashtag hashtag);

    void deleteHashtag(Long id);
}
