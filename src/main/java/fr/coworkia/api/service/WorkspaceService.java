package fr.coworkia.api.service;

import fr.coworkia.api.entity.Zone;
import fr.coworkia.api.entity.Workspace;
import fr.coworkia.api.repository.ZoneRepository;
import fr.coworkia.api.repository.WorkspaceRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
@Transactional(readOnly = true)
public class WorkspaceService {

    private final SiteService siteService;
    private final ZoneRepository zoneRepository;
    private final WorkspaceRepository workspaceRepository;

    public WorkspaceService(
        SiteService siteService,
        ZoneRepository zoneRepository,
        WorkspaceRepository workspaceRepository
    ) {
        this.siteService = siteService;
        this.zoneRepository = zoneRepository;
        this.workspaceRepository = workspaceRepository;
    }

    // récupération des zones après vérification des droits
    public List<Zone> getZonesBySiteId(Long siteId) {
        siteService.getSiteById(siteId);
        return zoneRepository.findBySiteId(siteId);
    }

    // récupération des espaces après vérification des droits
    public List<Workspace> getWorkspacesByZoneId(Long zoneId) {
        Zone zone = zoneRepository.findById(zoneId)
            .orElseThrow(() -> new EntityNotFoundException("Zone introuvable : " + zoneId));
        // vérifie que l'utilisateur a accès au site de cette zone
        Long siteId = zone.getSite().getId();
        siteService.getSiteById(siteId);
        return workspaceRepository.findByZoneId(zoneId);
    }
}
