package nl.fontys.s3.controller.DTO;

import lombok.Builder;
import lombok.Getter;

public record UserDTO (
        int id,
        String username,
        String name
) {
}
