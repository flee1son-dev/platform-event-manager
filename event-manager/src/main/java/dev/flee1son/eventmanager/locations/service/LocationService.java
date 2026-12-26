package dev.flee1son.eventmanager.locations.service;

import dev.flee1son.eventmanager.locations.converter.LocationDtoConverter;
import dev.flee1son.eventmanager.locations.converter.LocationEntityConverter;
import dev.flee1son.eventmanager.locations.dto.LocationCreateUpdateDto;
import dev.flee1son.eventmanager.locations.dto.LocationResponseDto;
import dev.flee1son.eventmanager.locations.repository.LocationEntity;
import dev.flee1son.eventmanager.locations.repository.LocationRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Slf4j
@Service
@Transactional
public class LocationService {
    private final LocationEntityConverter entityConverter;
    private final LocationDtoConverter dtoConverter;
    private final LocationRepository locationRepository;

    public LocationService(LocationEntityConverter entityConverter, LocationDtoConverter dtoConverter, LocationRepository locationRepository) {
        this.entityConverter = entityConverter;
        this.dtoConverter = dtoConverter;
        this.locationRepository = locationRepository;
    }

    @Transactional(readOnly = true)
    public List<LocationResponseDto> searchAllLocations() {
        List<LocationEntity> locationEntities = locationRepository.findAll();
        return locationEntities
                .stream()
                .map(entityConverter::toDomain)
                .map(dtoConverter::toDto)
                .toList();
    }

    public LocationResponseDto createLocation(LocationCreateUpdateDto request) {
        var location = dtoConverter.toDomain(request);
        var locationToSave = entityConverter.toEntity(location);
        var savedLocation = locationRepository.save(locationToSave);

        return dtoConverter.toDto(savedLocation);
    }

    public void deleteLocation(Long id) {
        if(!locationRepository.existsById(id)){
            throw new EntityNotFoundException("Location not found");
        }

        locationRepository.deleteById(id);

    }

    @Transactional(readOnly = true)
    public LocationResponseDto getLocationById(Long id) {
        return dtoConverter.toDto(
                locationRepository.findById(id).orElseThrow(
                        () -> new EntityNotFoundException("Location not found")
                )
        );
    }

    public LocationResponseDto updateLocation(Long id, LocationCreateUpdateDto request) {
        if(!locationRepository.existsById(id)){
            throw new EntityNotFoundException("Location not found");
        }
        locationRepository.updateLocation(
                id,
                request.name(),
                request.address(),
                request.capacity(),
                request.description()
        );

        return dtoConverter.toDto(
                locationRepository.findById(id).orElseThrow()
        );
    }
}
