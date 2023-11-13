package nl.fontys.s3.controller.RequestsAndResponses.Hashtag;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class HashtagResponse {
    private Long id;
    private String name;
}
