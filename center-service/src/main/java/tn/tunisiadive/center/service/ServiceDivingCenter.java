package tn.tunisiadive.center.service;

import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import tn.tunisiadive.center.entities.DivingCenter;
import tn.tunisiadive.center.repository.DivingCenterRepository;

@Service
@AllArgsConstructor
public class ServiceDivingCenter implements IServiceDivingCenter {
    private final DivingCenterRepository repository;

    public Page<DivingCenter> getAll(int page, int size) {
        // Trier par identifiant pour garder le même ordre entre les pages.
        Pageable pageable = PageRequest.of(page, size, Sort.by("id").ascending());
        return repository.findAll(pageable);
    }

    public DivingCenter getById(int id) {
        return repository.findById(id).orElse(null);
    }

    public DivingCenter add(DivingCenter center) {
        if (center.getName() == null || center.getName().isBlank()
                || center.getCity() == null || center.getCity().isBlank()
                || center.getPhone() == null || center.getPhone().isBlank()) {
            return null;
        }
        center.setId(0);
        return repository.save(center);
    }
}
