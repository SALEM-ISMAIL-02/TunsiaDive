package tn.tunisiadive.center.controller;

import java.util.List;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tn.tunisiadive.center.entities.DiveSite;
import tn.tunisiadive.center.service.IServiceDiveSite;

@RestController
@RequestMapping("/api/sites")
@AllArgsConstructor
public class DiveSiteRestController {
    private final IServiceDiveSite service;

    @GetMapping
    public List<DiveSite> getAll(@RequestParam(required = false) Integer centerId) {
        return service.getAll(centerId);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable int id) {
        DiveSite result = service.getById(id);
        if (result == null) {
            return new ResponseEntity<>("Identifiant inconnu", HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(result, HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<?> add(@RequestBody DiveSite site) {
        DiveSite result = service.add(site);
        if (result == null) {
            return new ResponseEntity<>("Données invalides", HttpStatus.BAD_REQUEST);
        }
        return new ResponseEntity<>(result, HttpStatus.CREATED);
    }
}
