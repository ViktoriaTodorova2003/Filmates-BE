package nl.fontys.s3.controller.Converters;
import nl.fontys.s3.controller.RequestsAndResponses.Hashtag.CreateHashtagRequest;
import nl.fontys.s3.controller.RequestsAndResponses.Hashtag.HashtagResponse;
import nl.fontys.s3.domain.Hashtag;

public class HashtagConverter {

    public static Hashtag mapRequestToHashtag(CreateHashtagRequest request)
    {
        return Hashtag.builder()
                .id(request.getId())
                .name(request.getName())
                .build();
    }

    public static HashtagResponse mapHashtagToResponse(Hashtag hashtag)
    {
        return HashtagResponse.builder()
                .id(hashtag.getId())
                .name(hashtag.getName())
                .build();
    }


}
