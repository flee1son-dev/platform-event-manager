package dev.flee1son.eventmanager.locations.converter;

import dev.flee1son.eventmanager.locations.dto.LocationRequestDto;
import dev.flee1son.eventmanager.locations.dto.LocationResponseDto;
import dev.flee1son.eventmanager.locations.service.Location;
import org.springframework.stereotype.Component;

@Component
public class LocationDtoConverter {
    public Location toDomain(LocationResponseDto dto){
        return new Location(
                dto.id(),
                dto.name(),
                dto.address(),
                dto.capacity(),
                dto.description()
        );
    }

    public Location toDomain(LocationRequestDto dto){
        return new Location(
                null,
                dto.name(),
                dto.address(),
                dto.capacity(),
                dto.description()
        );
    }

    public LocationResponseDto toDto(Location domain){
        return new LocationResponseDto(
                domain.id(),
                domain.name(),
                domain.address(),
                domain.capacity(),
                domain.description()
        );
    }
}
