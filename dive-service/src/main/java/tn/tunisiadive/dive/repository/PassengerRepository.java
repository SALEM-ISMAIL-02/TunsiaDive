package tn.tunisiadive.dive.repository;

import java.util.List;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import tn.tunisiadive.dive.entities.Passenger;

public interface PassengerRepository extends JpaRepository<Passenger, Integer> {
    Passenger findByBookingId(int bookingId);

    @EntityGraph(attributePaths = {"session"})
    List<Passenger> findAllBySessionId(int sessionId);
}
