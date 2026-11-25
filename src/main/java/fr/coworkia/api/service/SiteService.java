package fr.coworkia.api.service;

import fr.coworkia.api.entity.Site;
import fr.coworkia.api.repository.SiteRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
@Transactional(readOnly = true)
public class SiteService {

    private final SiteRepository siteRepository;

    public SiteService(SiteRepository siteRepository) {
        this.siteRepository = siteRepository;
    }

    public List<Site> getAllSites() {
        return siteRepository.findAll();
    }

    public Site getSiteById(Long siteId) {
        return siteRepository.findById(siteId)
            .orElseThrow(() ->
                new EntityNotFoundException(
                    "Site introuvable : " + siteId
                )
            );
    }
}
