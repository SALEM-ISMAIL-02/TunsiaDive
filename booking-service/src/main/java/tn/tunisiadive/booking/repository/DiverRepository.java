package tn.tunisiadive.booking.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.tunisiadive.booking.entities.Diver;

public interface DiverRepository extends JpaRepository<Diver, Integer> {
}
