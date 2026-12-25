package tn.tunisiadive.dive.service;

import java.util.List;
import tn.tunisiadive.dive.entities.Passenger;
import tn.tunisiadive.dive.messaging.BookingConfirmed;

public interface IServicePassenger {
    void add(BookingConfirmed message);
    List<Passenger> getBySession(int sessionId);
}
