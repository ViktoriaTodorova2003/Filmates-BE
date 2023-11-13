package nl.fontys.s3.controller.RequestsAndResponses.Actor;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class ActorResponse {
    private Long id;
    private String name;
}
