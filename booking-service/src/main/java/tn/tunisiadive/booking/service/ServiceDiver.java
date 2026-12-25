package tn.tunisiadive.booking.service;

import java.util.List;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import tn.tunisiadive.booking.entities.Diver;
import tn.tunisiadive.booking.repository.DiverRepository;

@Service
@AllArgsConstructor
public class ServiceDiver implements IServiceDiver {
    private final DiverRepository repository;

    public List<Diver> getAll() {
        return repository.findAll();
    }

    public Diver getById(int id) {
        return repository.findById(id).orElse(null);
    }

    public Diver add(Diver diver) {
        if (diver.getFullName() == null || diver.getFullName().isBlank()
                || level(diver.getCertification()) == 0) {
            return null;
        }
        diver.setId(0);
        return repository.save(diver);
    }

    // Ordre simplifié pour le projet universitaire.
    public int level(String certification) {
        if ("BEGINNER".equals(certification)) return 1;
        if ("OPEN_WATER".equals(certification)) return 2;
        if ("ADVANCED".equals(certification)) return 3;
        return 0;
    }
}
