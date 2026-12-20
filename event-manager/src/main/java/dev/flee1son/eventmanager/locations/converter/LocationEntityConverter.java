package dev.flee1son.eventmanager.locations.converter;

import dev.flee1son.eventmanager.locations.repository.LocationEntity;
import dev.flee1son.eventmanager.locations.service.Location;
import org.springframework.stereotype.Component;

@Component
public class LocationEntityConverter {
    public Location toDomain(LocationEntity entity){
        return new Location(
                entity.getId(),
                entity.getName(),
                entity.getAddress(),
                entity.getCapacity(),
                entity.getDescription()
        );
    }

    public LocationEntity toEntity(Location domain){
        return new LocationEntity(
                domain.id(),
                domain.name(),
                domain.address(),
                domain.capacity(),
                domain.description()
        );
    }
}
