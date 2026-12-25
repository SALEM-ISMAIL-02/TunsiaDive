package tn.tunisiadive.booking.repository;

import java.util.List;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import tn.tunisiadive.booking.entities.Booking;

public interface BookingRepository extends JpaRepository<Booking, Integer> {
    // Premier contrôle du doublon. La base impose aussi le couple unique.
    Booking findByDiverIdAndSessionId(int diverId, int sessionId);

    // Une seule requête pour les réservations et leurs plongeurs.
    @EntityGraph(attributePaths = {"diver"})
    List<Booking> findAll();
}
