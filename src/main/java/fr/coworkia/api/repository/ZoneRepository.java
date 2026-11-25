package fr.coworkia.api.repository;

import fr.coworkia.api.entity.Zone;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ZoneRepository extends JpaRepository<Zone, Long> {

    List<Zone> findBySiteId(Long siteId);

}