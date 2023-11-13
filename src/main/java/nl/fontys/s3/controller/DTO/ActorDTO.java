package nl.fontys.s3.controller.DTO;

import lombok.Builder;

@Builder
public record ActorDTO (
    Long id,
    String name
) {}
