package nl.fontys.s3.business.Impl;
import lombok.AllArgsConstructor;
import nl.fontys.s3.business.Converters.HashtagConverter;
import nl.fontys.s3.business.Interfaces.HashtagService;
import nl.fontys.s3.domain.Hashtag;
import nl.fontys.s3.persistence.Interfaces.HashtagRepository;
import nl.fontys.s3.persistence.entity.HashtagEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@AllArgsConstructor
public class HashtagServiceImpl implements HashtagService {
    private HashtagRepository hashtagRepository;
    private HashtagConverter hashtagConverter;

    @Override
    public List<Hashtag> getAllHashtags()
    {
        List<Hashtag> allHashtags = new ArrayList<>();
        for (HashtagEntity entity : hashtagRepository.findAll())
        {
            allHashtags.add(hashtagConverter.convert(entity));
        }
        return allHashtags;
    }

    @Override
    public Hashtag getHashtagById(Long id)
    {
        return hashtagConverter.convert(hashtagRepository.findById(id).orElse(null));
    }

    @Override
    public Hashtag createHashtag(Hashtag hashtag)
    {
        return hashtagConverter.convert(hashtagRepository.save(hashtagConverter.convert(hashtag)));
    }

    @Override
    public void deleteHashtag(Long id)
    {
        hashtagRepository.deleteById(id);
    }

}
