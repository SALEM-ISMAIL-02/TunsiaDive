package tn.tunisiadive.booking.controller;

import java.util.List;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tn.tunisiadive.booking.entities.Diver;
import tn.tunisiadive.booking.service.IServiceDiver;

@RestController
@RequestMapping("/api/divers")
@AllArgsConstructor
public class DiverRestController {
    private final IServiceDiver service;

    @GetMapping
    public List<Diver> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable int id) {
        Diver result = service.getById(id);
        if (result == null) {
            return new ResponseEntity<>("Identifiant inconnu", HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(result, HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<?> add(@RequestBody Diver diver) {
        Diver result = service.add(diver);
        if (result == null) {
            return new ResponseEntity<>("Données invalides", HttpStatus.BAD_REQUEST);
        }
        return new ResponseEntity<>(result, HttpStatus.CREATED);
    }
}
