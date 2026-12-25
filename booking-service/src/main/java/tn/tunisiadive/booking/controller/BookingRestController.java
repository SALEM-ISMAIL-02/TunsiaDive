package tn.tunisiadive.booking.controller;

import feign.FeignException;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import java.util.List;
import lombok.AllArgsConstructor;
import org.springframework.amqp.AmqpException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tn.tunisiadive.booking.dto.BookingDTO;
import tn.tunisiadive.booking.service.IServiceBooking;

@RestController
@RequestMapping("/api/bookings")
@AllArgsConstructor
public class BookingRestController {
    private final IServiceBooking service;

    @GetMapping
    public List<BookingDTO> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable int id) {
        BookingDTO result = service.getById(id);
        if (result == null) {
            return new ResponseEntity<>("Identifiant inconnu", HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(result, HttpStatus.OK);
    }

    @PostMapping
    @ApiResponses({
        @ApiResponse(responseCode = "201", description = "Réservation confirmée"),
        @ApiResponse(responseCode = "409", description = "Réservation refusée"),
        @ApiResponse(responseCode = "503", description = "Service distant ou RabbitMQ indisponible")
    })
    public ResponseEntity<?> add(@RequestBody BookingDTO dto) {
        BookingDTO result;
        try {
            result = service.add(dto);
        } catch (AmqpException e) {
            return new ResponseEntity<>("Réservation enregistrée, envoi RabbitMQ en échec. Vérifier le manifeste.",
                    HttpStatus.SERVICE_UNAVAILABLE);
        } catch (FeignException e) {
            return new ResponseEntity<>("Service distant indisponible", HttpStatus.SERVICE_UNAVAILABLE);
        }
        if (result == null) {
            return new ResponseEntity<>("Réservation refusée", HttpStatus.CONFLICT);
        }
        return new ResponseEntity<>(result, HttpStatus.CREATED);
    }
}
