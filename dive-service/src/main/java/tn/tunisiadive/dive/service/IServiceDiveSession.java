package tn.tunisiadive.dive.service;

import java.util.List;
import tn.tunisiadive.dive.entities.DiveSession;

public interface IServiceDiveSession {
    List<DiveSession> getAll();
    DiveSession getById(int id);
    DiveSession add(DiveSession session);
    boolean reserve(int id);
}
