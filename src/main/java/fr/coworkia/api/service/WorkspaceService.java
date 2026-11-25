package fr.coworkia.api.service;

import fr.coworkia.api.entity.Zone;
import fr.coworkia.api.entity.Workspace;
import fr.coworkia.api.repository.SiteRepository;
import fr.coworkia.api.repository.ZoneRepository;
import fr.coworkia.api.repository.WorkspaceRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
@Transactional(readOnly = true)
public class WorkspaceService {

    private final SiteRepository siteRepository;
    private final ZoneRepository zoneRepository;
    private final WorkspaceRepository workspaceRepository;

    public WorkspaceService(
        SiteRepository siteRepository,
        ZoneRepository zoneRepository,
        WorkspaceRepository workspaceRepository
    ) {
        this.siteRepository = siteRepository;
        this.zoneRepository = zoneRepository;
        this.workspaceRepository = workspaceRepository;
    }

    public List<Zone> getZonesBySiteId(Long siteId) {
        if (!siteRepository.existsById(siteId)) {
            throw new EntityNotFoundException(
                "Site introuvable : " + siteId
            );
        }
        return zoneRepository.findBySiteId(siteId);
    }

    public List<Workspace> getWorkspacesByZoneId(Long zoneId) {
        if (!zoneRepository.existsById(zoneId)) {
            throw new EntityNotFoundException(
                "Zone introuvable : " + zoneId
            );
        }
        return workspaceRepository.findByZoneId(zoneId);
    }
}
