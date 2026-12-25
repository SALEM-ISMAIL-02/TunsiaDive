package tn.tunisiadive.dive.controller;

import feign.FeignException;
import java.util.List;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tn.tunisiadive.dive.entities.DiveSession;
import tn.tunisiadive.dive.service.IServiceDiveSession;
import tn.tunisiadive.dive.service.IServicePassenger;

@RestController
@RequestMapping("/api/sessions")
@AllArgsConstructor
public class DiveSessionRestController {
    private final IServiceDiveSession service;
    private final IServicePassenger passengers;

    @GetMapping
    public List<DiveSession> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable int id) {
        DiveSession result = service.getById(id);
        if (result == null) {
            return new ResponseEntity<>("Identifiant inconnu", HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(result, HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<?> add(@RequestBody DiveSession session) {
        DiveSession result;
        try {
            result = service.add(session);
        } catch (FeignException e) {
            return new ResponseEntity<>("Service distant indisponible", HttpStatus.SERVICE_UNAVAILABLE);
        }
        if (result == null) {
            return new ResponseEntity<>("Données invalides", HttpStatus.BAD_REQUEST);
        }
        return new ResponseEntity<>(result, HttpStatus.CREATED);
    }

    @GetMapping("/{id}/passengers")
    public ResponseEntity<?> manifest(@PathVariable int id) {
        if (service.getById(id) == null) {
            return new ResponseEntity<>("Sortie inconnue", HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(passengers.getBySession(id), HttpStatus.OK);
    }

    // Appel interne de booking-service, interdit par la passerelle.
    @PostMapping("/{id}/reserve")
    public boolean reserve(@PathVariable int id) {
        return service.reserve(id);
    }
}
