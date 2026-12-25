package tn.tunisiadive.center.service;

import java.util.List;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import tn.tunisiadive.center.entities.DiveSite;
import tn.tunisiadive.center.entities.DivingCenter;
import tn.tunisiadive.center.repository.DiveSiteRepository;
import tn.tunisiadive.center.repository.DivingCenterRepository;

@Service
@AllArgsConstructor
public class ServiceDiveSite implements IServiceDiveSite {
    private final DiveSiteRepository repository;
    private final DivingCenterRepository centers;

    public List<DiveSite> getAll(Integer centerId) {
        if (centerId != null) {
            return repository.findAllByCenterId(centerId);
        }
        return repository.findAll();
    }

    public DiveSite getById(int id) {
        return repository.findById(id).orElse(null);
    }

    public DiveSite add(DiveSite site) {
        if (site.getName() == null || site.getName().isBlank() || site.getMaxDepth() <= 0
                || site.getDifficulty() == null || site.getDifficulty().isBlank() || site.getCenter() == null) {
            return null;
        }
        // Seul l’identifiant du centre est fourni par le client.
        DivingCenter center = centers.findById(site.getCenter().getId()).orElse(null);
        if (center == null) {
            return null;
        }
        site.setCenter(center);
        site.setId(0);
        return repository.save(site);
    }
}
