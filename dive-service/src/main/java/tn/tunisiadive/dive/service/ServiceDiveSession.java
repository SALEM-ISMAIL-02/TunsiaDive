package tn.tunisiadive.dive.service;

import feign.FeignException;
import java.time.LocalDateTime;
import java.util.List;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.tunisiadive.dive.clients.CenterRestClient;
import tn.tunisiadive.dive.entities.DiveSession;
import tn.tunisiadive.dive.model.DiveSite;
import tn.tunisiadive.dive.repository.DiveSessionRepository;

@Service
@AllArgsConstructor
public class ServiceDiveSession implements IServiceDiveSession {
    private final DiveSessionRepository repository;
    private final CenterRestClient centers;

    public List<DiveSession> getAll() {
        return repository.findAll();
    }

    public DiveSession getById(int id) {
        return repository.findById(id).orElse(null);
    }

    public DiveSession add(DiveSession session) {
        if (session.getCapacity() <= 0 || session.getCenterId() <= 0 || session.getSiteId() <= 0
                || session.getDateTime() == null || !session.getDateTime().isAfter(LocalDateTime.now())
                || level(session.getRequiredCertification()) == 0) {
            return null;
        }
        // Le site appartient à une autre base, donc on vérifie son centre par HTTP.
        try {
            DiveSite site = centers.getSite(session.getSiteId());
            if (site.getCenter().getId() != session.getCenterId()) {
                return null;
            }
        } catch (FeignException.NotFound e) {
            return null;
        }
        session.setReservedPlaces(0);
        session.setStatus("OPEN");
        session.setId(0);
        return repository.save(session);
    }

    // Le dernier contrôle et la modification de la sortie sont locaux.
    @Transactional
    public boolean reserve(int id) {
        DiveSession session = getById(id);
        if (session == null || !"OPEN".equals(session.getStatus())
                || !session.getDateTime().isAfter(LocalDateTime.now())
                || session.getReservedPlaces() >= session.getCapacity()) {
            return false;
        }
        session.setReservedPlaces(session.getReservedPlaces() + 1);
        if (session.getReservedPlaces() == session.getCapacity()) {
            session.setStatus("FULL");
        }
        repository.save(session);
        return true;
    }

    // Ordre simplifié pour le projet universitaire.
    private int level(String certification) {
        if ("BEGINNER".equals(certification)) return 1;
        if ("OPEN_WATER".equals(certification)) return 2;
        if ("ADVANCED".equals(certification)) return 3;
        return 0;
    }
}
