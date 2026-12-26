package dev.flee1son.eventmanager.locations.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record LocationResponseDto(
        @NotNull
        @Size(max = 50)
        Long id,

        @NotNull
        String name,

        @NotNull
        String address,

        @NotNull
        @Min(0)
        Integer capacity,

        @NotNull
        @Size(min = 10, max = 350)
        String description


) {
}
