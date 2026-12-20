package dev.flee1son.eventmanager.locations.controller;

import dev.flee1son.eventmanager.locations.converter.LocationDtoConverter;
import dev.flee1son.eventmanager.locations.dto.LocationRequestDto;
import dev.flee1son.eventmanager.locations.dto.LocationResponseDto;
import dev.flee1son.eventmanager.locations.service.LocationService;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/locations")
@Slf4j
public class LocationController {

    private final LocationService locationService;

    private final LocationDtoConverter dtoConverter;

    public LocationController(LocationService locationService, LocationDtoConverter dtoConverter) {
        this.locationService = locationService;
        this.dtoConverter = dtoConverter;
    }

    @GetMapping
    public ResponseEntity<List<LocationResponseDto>> searchAllLocations(){
        log.info("Get request for all locations");

        var response = locationService.searchAllLocations()
                .stream()
                .map(dtoConverter::toDto)
                .toList();

        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @PostMapping
    public ResponseEntity<LocationResponseDto> createLocation(
            @Valid @RequestBody LocationRequestDto request
    ){
        log.info("Get request for create location: request = {}", request);

        var location = locationService.createLocation(dtoConverter.toDomain(request));

        var response = dtoConverter.toDto(location);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @DeleteMapping("{id}")
    public ResponseEntity<Void> deleteLocation(
            @PathVariable("id") Long id
    ){
        log.info("Get request for delete location: id={}", id);

        locationService.deleteLocation(id);

        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }

    @GetMapping("{id}")
    public ResponseEntity<LocationResponseDto> getLocation(
            @PathVariable("id") Long id
    ){
        log.info("Get request for get location: id={}", id);

        var response = dtoConverter.toDto(locationService.getLocationById(id));

        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @PutMapping("{id}")
    public ResponseEntity<LocationResponseDto> updateLocation(
            @PathVariable("id") Long id,
            @Valid @RequestBody LocationRequestDto request
    ){
        log.info("Get request for update location: id={}, request={}", id, request);

        var response = dtoConverter.toDto(
                locationService.updateLocation(
                        id,
                        dtoConverter.toDomain(request)
                )
        );

        return ResponseEntity.status(HttpStatus.OK).body(response);
    }
}
