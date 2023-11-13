package nl.fontys.s3.controller.RequestsAndResponses.Hashtag;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CreateHashtagRequest {
    private Long id;
    private String name;
}
