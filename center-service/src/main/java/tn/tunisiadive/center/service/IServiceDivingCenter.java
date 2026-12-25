package tn.tunisiadive.center.service;

import org.springframework.data.domain.Page;
import tn.tunisiadive.center.entities.DivingCenter;

public interface IServiceDivingCenter {
    Page<DivingCenter> getAll(int page, int size);
    DivingCenter getById(int id);
    DivingCenter add(DivingCenter center);
}
