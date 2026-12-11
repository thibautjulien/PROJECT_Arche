package be.thibaut.arche.api.controllers;

import be.thibaut.arche.api.model.species.requests.SpeciesRequest;
import be.thibaut.arche.api.model.species.responses.SpeciesResponse;
import be.thibaut.arche.bll.services.SpeciesService;
import be.thibaut.arche.dl.entities.Species;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/species")
@RequiredArgsConstructor
public class SpeciesController {

    private final SpeciesService speciesService;

    @GetMapping
    public ResponseEntity<List<SpeciesResponse>> findAll() {
        return ResponseEntity.ok(
                speciesService.findAll().stream().map(SpeciesResponse::fromSpecies).toList()
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<SpeciesResponse> findById(@PathVariable Integer id) {
        return ResponseEntity.ok(SpeciesResponse.fromSpecies(speciesService.findById(id)));
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping
    public ResponseEntity<SpeciesResponse> create(@Valid @RequestBody SpeciesRequest request) {
        Species species = speciesService.create(request.toSpecies());
        return ResponseEntity.status(HttpStatus.CREATED).body(SpeciesResponse.fromSpecies(species));
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/{id}")
    public ResponseEntity<SpeciesResponse> update(@PathVariable Integer id, @Valid @RequestBody SpeciesRequest request) {
        Species species = speciesService.update(id, request.toSpecies());
        return ResponseEntity.ok(SpeciesResponse.fromSpecies(species));
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping("/{id}/compatibilities/{otherId}")
    public ResponseEntity<SpeciesResponse> addCompatibility(@PathVariable Integer id, @PathVariable Integer otherId) {
        return ResponseEntity.ok(SpeciesResponse.fromSpecies(speciesService.addCompatibility(id, otherId)));
    }

    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}/compatibilities/{otherId}")
    public ResponseEntity<SpeciesResponse> removeCompatibility(@PathVariable Integer id, @PathVariable Integer otherId) {
        return ResponseEntity.ok(SpeciesResponse.fromSpecies(speciesService.removeCompatibility(id, otherId)));
    }
}