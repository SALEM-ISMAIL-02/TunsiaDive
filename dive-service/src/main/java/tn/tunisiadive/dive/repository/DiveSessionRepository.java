package tn.tunisiadive.dive.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.tunisiadive.dive.entities.DiveSession;

public interface DiveSessionRepository extends JpaRepository<DiveSession, Integer> {
}
