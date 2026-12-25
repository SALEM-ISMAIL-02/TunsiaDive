package tn.tunisiadive.dive.service;

import java.util.List;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.tunisiadive.dive.entities.DiveSession;
import tn.tunisiadive.dive.entities.Passenger;
import tn.tunisiadive.dive.messaging.BookingConfirmed;
import tn.tunisiadive.dive.repository.PassengerRepository;

@Service
@AllArgsConstructor
public class ServicePassenger implements IServicePassenger {
    private final PassengerRepository repository;
    private final IServiceDiveSession sessions;

    @Transactional
    public void add(BookingConfirmed message) {
        // Si RabbitMQ livre le message deux fois, on garde une seule ligne.
        if (repository.findByBookingId(message.getBookingId()) != null) {
            return;
        }
        DiveSession session = sessions.getById(message.getSessionId());
        if (session == null) {
            throw new IllegalArgumentException("Sortie inconnue");
        }
        Passenger passenger = new Passenger();
        passenger.setBookingId(message.getBookingId());
        passenger.setDiverId(message.getDiverId());
        passenger.setFullName(message.getFullName());
        passenger.setCertification(message.getCertification());
        passenger.setSession(session);
        // La place a déjà été comptée par l'appel Feign.
        repository.save(passenger);
    }

    public List<Passenger> getBySession(int sessionId) {
        return repository.findAllBySessionId(sessionId);
    }
}
