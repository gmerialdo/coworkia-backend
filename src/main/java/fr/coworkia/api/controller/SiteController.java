package fr.coworkia.api.controller;

import fr.coworkia.api.entity.Site;
import fr.coworkia.api.service.SiteService;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import fr.coworkia.api.dto.SiteResponse;

@RestController
@RequestMapping("/api/sites")
public class SiteController {

    private final SiteService siteService;

    public SiteController(SiteService siteService) {
        this.siteService = siteService;
    }

    @GetMapping
    public List<SiteResponse> getAllSites() {
        return siteService.getAllSites()
            .stream()
            .map(site -> new SiteResponse(
                site.getId(),
                site.getName(),
                site.getAddress()
            ))
            .toList();
    }

    @GetMapping("/{siteId}")
    public SiteResponse getSiteById(@PathVariable Long siteId) {
        var site = siteService.getSiteById(siteId);
        return new SiteResponse(
            site.getId(),
            site.getName(),
            site.getAddress()
        );
    }

}
