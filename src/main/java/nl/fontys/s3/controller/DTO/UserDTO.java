package nl.fontys.s3.controller.DTO;

import lombok.Builder;
import lombok.Getter;

@Builder
public record UserDTO (
        Long id,
        String username,
        String name
) {
}
