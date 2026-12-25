package tn.tunisiadive.booking.service;

import feign.FeignException;
import java.time.LocalDateTime;
import java.util.List;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import tn.tunisiadive.booking.clients.DiveRestClient;
import tn.tunisiadive.booking.dto.BookingDTO;
import tn.tunisiadive.booking.entities.Booking;
import tn.tunisiadive.booking.entities.Diver;
import tn.tunisiadive.booking.mapper.BookingMapper;
import tn.tunisiadive.booking.messaging.BookingProducer;
import tn.tunisiadive.booking.model.DiveSession;
import tn.tunisiadive.booking.repository.BookingRepository;

@Service
@AllArgsConstructor
public class ServiceBooking implements IServiceBooking {
    private final BookingRepository repository;
    private final BookingMapper mapper;
    private final IServiceDiver divers;
    private final DiveRestClient dives;
    private final BookingProducer producer;

    public List<BookingDTO> getAll() {
        return mapper.toDTOList(repository.findAll());
    }

    public BookingDTO getById(int id) {
        Booking booking = repository.findById(id).orElse(null);
        return booking == null ? null : mapper.toDTO(booking);
    }

    public BookingDTO add(BookingDTO dto) {
        Diver diver = divers.getById(dto.getDiverId());
        if (diver == null || dto.getSessionId() <= 0
                || repository.findByDiverIdAndSessionId(diver.getId(), dto.getSessionId()) != null) {
            return null;
        }
        // On attend la réponse de dive-service avant de confirmer.
        try {
            DiveSession session = dives.getSession(dto.getSessionId());
            int required = divers.level(session.getRequiredCertification());
            if (required == 0 || divers.level(diver.getCertification()) < required
                    || !"OPEN".equals(session.getStatus())
                    || !session.getDateTime().isAfter(LocalDateTime.now())
                    || session.getReservedPlaces() >= session.getCapacity()) {
                return null;
            }
            if (!dives.reserve(session.getId())) {
                return null;
            }
        } catch (FeignException.NotFound e) {
            return null;
        }

        Booking booking = mapper.toEntity(dto);
        booking.setDiver(diver);
        booking.setCreatedAt(LocalDateTime.now().withNano(0));
        booking.setStatus("CONFIRMED");
        // Sans transaction englobante, la transaction de save se termine avant l'envoi.
        Booking saved = repository.save(booking);
        producer.publish(saved);
        return mapper.toDTO(saved);
    }
}
