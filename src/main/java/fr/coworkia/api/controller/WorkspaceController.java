package fr.coworkia.api.controller;

import fr.coworkia.api.dto.ZoneResponse;
import fr.coworkia.api.dto.WorkspaceResponse;
import fr.coworkia.api.service.WorkspaceService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api")
public class WorkspaceController {

    private final WorkspaceService workspaceService;

    public WorkspaceController(WorkspaceService workspaceService) {
        this.workspaceService = workspaceService;
    }

    @GetMapping("/sites/{siteId}/zones")
    public List<ZoneResponse> getZones(
        @PathVariable Long siteId
    ) {
        return workspaceService.getZonesBySiteId(siteId)
            .stream()
            .map(zone -> new ZoneResponse(
                zone.getId(),
                zone.getName(),
                zone.getDescription()
            ))
            .toList();
    }

    @GetMapping("/zones/{zoneId}/workspaces")
    public List<WorkspaceResponse> getWorkspaces(
        @PathVariable Long zoneId
    ) {
        return workspaceService.getWorkspacesByZoneId(zoneId)
            .stream()
            .map(workspace -> new WorkspaceResponse(
                workspace.getId(),
                workspace.getCode(),
                workspace.getZone().getId()
            ))
            .toList();
    }
}
