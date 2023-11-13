package nl.fontys.s3.controller;

import jakarta.validation.Valid;

import nl.fontys.s3.business.Interfaces.ActorService;
import nl.fontys.s3.business.Interfaces.HashtagService;

import nl.fontys.s3.controller.Converters.ActorConverter;
import nl.fontys.s3.controller.Converters.HashtagConverter;
import nl.fontys.s3.controller.RequestsAndResponses.Actor.ActorResponse;
import nl.fontys.s3.controller.RequestsAndResponses.Hashtag.CreateHashtagRequest;
import nl.fontys.s3.controller.RequestsAndResponses.Hashtag.HashtagResponse;

import nl.fontys.s3.domain.Hashtag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/hashtag")
public class HashtagController {

    private HashtagService hashtagService;
    @Autowired
    public HashtagController (HashtagService hashtagService)
    {
        this.hashtagService = hashtagService;
    }

    @PostMapping()
    public ResponseEntity<HashtagResponse> createHashtag(@RequestBody @Valid CreateHashtagRequest request)
    {
        Hashtag newHashtag = hashtagService.createHashtag(HashtagConverter.mapRequestToHashtag(request));
        return ResponseEntity.status(HttpStatus.CREATED).body(HashtagConverter.mapHashtagToResponse(newHashtag));
    }

    @DeleteMapping("{id}")
    public ResponseEntity<Void> deleteHastag(@PathVariable Long id)
    {
        hashtagService.deleteHashtag(id);
        return ResponseEntity.noContent().build();
    }

    //TODO refactor this return and add GetAll()
    @GetMapping("{id}")
    public HashtagResponse getHashtag(@PathVariable Long id)
    {
        return HashtagConverter.mapHashtagToResponse(hashtagService.getHashtagById(id));
    }
}
