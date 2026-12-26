package dev.flee1son.eventmanager.locations.service;

public record Location(
        Long id,

        String name,

        String address,

        Integer capacity,

        String description
) {
}
