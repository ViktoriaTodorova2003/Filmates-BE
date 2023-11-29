package nl.fontys.s3.business;

import nl.fontys.s3.business.Converters.ActorConverter;
import nl.fontys.s3.business.Converters.HashtagConverter;
import nl.fontys.s3.business.Impl.ActorServiceImpl;
import nl.fontys.s3.business.Impl.HashtagServiceImpl;
import nl.fontys.s3.domain.Actor;
import nl.fontys.s3.domain.Hashtag;
import nl.fontys.s3.persistence.Interfaces.ActorRepository;
import nl.fontys.s3.persistence.Interfaces.HashtagRepository;
import nl.fontys.s3.persistence.entity.ActorEntity;
import nl.fontys.s3.persistence.entity.HashtagEntity;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static org.mockito.Mockito.*;

public class HashtagServiceImplTest {

    HashtagRepository hashtagRepository = mock(HashtagRepository.class);
    HashtagConverter hashtagConverter = mock(HashtagConverter.class);
    HashtagServiceImpl hashtagServiceImpl = new HashtagServiceImpl(hashtagRepository, hashtagConverter);
    private final Long validId = 1L;
    private final String validName = "cars";
    private List<Hashtag> allHashtags = new ArrayList<>();
    private List<HashtagEntity> allHashtagEntities = new ArrayList<>();
    private final Hashtag exampleHashtag = Hashtag.builder()
            .id(validId)
            .name(validName)
            .build();
    private final HashtagEntity hashtagEntity = HashtagEntity.builder()
            .id(validId)
            .name(validName)
            .build();

    @Test
    public void read_getHashtagByIdSuccessfully() {
        //arrange
        when(hashtagRepository.findById(validId)).thenReturn(Optional.of(hashtagEntity));
        when(hashtagConverter.convert(hashtagEntity)).thenReturn(exampleHashtag);

        //act
        Hashtag actualHashtag = hashtagServiceImpl.getHashtagById(validId);

        //assert
        Assertions.assertEquals(validId, actualHashtag.getId());
        Assertions.assertEquals(validName, actualHashtag.getName());
        verify(hashtagRepository).findById(validId);
    }

    @Test
    public void getAllActors_ReturnsListOfActors() {
        //arrange
        allHashtags.add(exampleHashtag);
        allHashtagEntities.add(hashtagEntity);
        when(hashtagRepository.findAll()).thenReturn(allHashtagEntities);
        when(hashtagConverter.convert(hashtagEntity)).thenReturn(exampleHashtag);

        //act
        List<Hashtag> actualHashtags = hashtagServiceImpl.getAllHashtags();

        //assert
        Assertions.assertEquals(allHashtags.size(), actualHashtags.size());
        Assertions.assertEquals(allHashtags.get(0).getId(), actualHashtags.get(0).getId());
        Assertions.assertEquals(allHashtags.get(0).getName(), actualHashtags.get(0).getName());
        verify(hashtagRepository).findAll();
    }

    @Test
    public void create_CreateHashtagSuccessfully() {
        //arrange
        when(hashtagRepository.save(hashtagEntity)).thenReturn(hashtagEntity);
        when(hashtagConverter.convert(exampleHashtag)).thenReturn(hashtagEntity);
        when(hashtagConverter.convert(hashtagEntity)).thenReturn(exampleHashtag);

        //act
        Hashtag actualHashtag = hashtagServiceImpl.createHashtag(exampleHashtag);

        //assert
        Assertions.assertEquals(validId, actualHashtag.getId());
        Assertions.assertEquals(exampleHashtag.getId(), actualHashtag.getId());
        Assertions.assertEquals(exampleHashtag.getName(), actualHashtag.getName());
        verify(hashtagRepository).save(hashtagEntity);
    }

    @Test
    public void delete_DeleteHashtagSuccessfully()
    {
        //arrange
        Long hashtagIdToDelete = 1L;

        //act
        hashtagServiceImpl.deleteHashtag(hashtagIdToDelete);

        //assert
        verify(hashtagRepository).deleteById(hashtagIdToDelete);
    }
}
