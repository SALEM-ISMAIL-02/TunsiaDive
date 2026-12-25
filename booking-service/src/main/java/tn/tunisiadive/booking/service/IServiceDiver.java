package tn.tunisiadive.booking.service;

import java.util.List;
import tn.tunisiadive.booking.entities.Diver;

public interface IServiceDiver {
    List<Diver> getAll();
    Diver getById(int id);
    Diver add(Diver diver);
    int level(String certification);
}
