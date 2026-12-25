package tn.tunisiadive.center.controller;

import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tn.tunisiadive.center.entities.DivingCenter;
import tn.tunisiadive.center.service.IServiceDivingCenter;

@RestController
@RequestMapping("/api/centers")
@AllArgsConstructor
public class DivingCenterRestController {
    private final IServiceDivingCenter service;

    @GetMapping
    public ResponseEntity<?> getAll(@RequestParam(defaultValue = "0") int page,
                           @RequestParam(defaultValue = "5") int size) {
        if (page < 0 || size < 1 || size > 100) {
            return new ResponseEntity<>("Page ou taille incorrecte", HttpStatus.BAD_REQUEST);
        }
        Page<DivingCenter> result = service.getAll(page, size);
        return new ResponseEntity<>(result, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable int id) {
        DivingCenter result = service.getById(id);
        if (result == null) {
            return new ResponseEntity<>("Identifiant inconnu", HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(result, HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<?> add(@RequestBody DivingCenter center) {
        DivingCenter result = service.add(center);
        if (result == null) {
            return new ResponseEntity<>("Données invalides", HttpStatus.BAD_REQUEST);
        }
        return new ResponseEntity<>(result, HttpStatus.CREATED);
    }
}
