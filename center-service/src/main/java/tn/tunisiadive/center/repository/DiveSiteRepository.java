package tn.tunisiadive.center.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import tn.tunisiadive.center.entities.DiveSite;

public interface DiveSiteRepository extends JpaRepository<DiveSite, Integer> {
    List<DiveSite> findAllByCenterId(int centerId);
}
