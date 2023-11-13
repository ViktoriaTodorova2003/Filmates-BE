package nl.fontys.s3.controller.RequestsAndResponses;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class GetActorResponse {
    private Long id;
    private String Name;
}
