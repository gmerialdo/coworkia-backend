package fr.coworkia.api.repository;

import fr.coworkia.api.entity.Workspace;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface WorkspaceRepository extends JpaRepository<Workspace, Long> {

    List<Workspace> findByZoneId(Long zoneId);

    List<Workspace> findByZoneSiteId(Long siteId);

    long countByZoneSiteId(Long siteId);

}
