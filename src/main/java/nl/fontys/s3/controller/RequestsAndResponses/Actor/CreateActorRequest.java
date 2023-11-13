package nl.fontys.s3.controller.RequestsAndResponses.Actor;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CreateActorRequest {
    private Long id;
    private String name;
}
