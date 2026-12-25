package tn.tunisiadive.center.service;

import java.util.List;
import tn.tunisiadive.center.entities.DiveSite;

public interface IServiceDiveSite {
    List<DiveSite> getAll(Integer centerId);
    DiveSite getById(int id);
    DiveSite add(DiveSite site);
}
