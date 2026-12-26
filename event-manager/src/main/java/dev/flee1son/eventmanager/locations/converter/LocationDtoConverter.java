package dev.flee1son.eventmanager.locations.converter;

import dev.flee1son.eventmanager.locations.dto.LocationCreateUpdateDto;
import dev.flee1son.eventmanager.locations.dto.LocationResponseDto;
import dev.flee1son.eventmanager.locations.repository.LocationEntity;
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

    public Location toDomain(LocationCreateUpdateDto dto){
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

    public LocationResponseDto toDto(LocationEntity entity){
        return new LocationResponseDto(
                entity.getId(),
                entity.getName(),
                entity.getAddress(),
                entity.getCapacity(),
                entity.getDescription()
        );
        }
}
