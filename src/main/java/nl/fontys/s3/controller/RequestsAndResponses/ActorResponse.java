package nl.fontys.s3.controller.RequestsAndResponses;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class ActorResponse {
    private Long id;
    private String name;
}
