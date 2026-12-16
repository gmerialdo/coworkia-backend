package fr.coworkia.api.service;

import fr.coworkia.api.entity.Site;
import fr.coworkia.api.repository.UserSiteRepository;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
@Transactional(readOnly = true)
public class SiteService {

    private final UserSiteRepository userSiteRepository;

    public SiteService(UserSiteRepository userSiteRepository) {
        this.userSiteRepository = userSiteRepository;
    }

    private String getCurrentUsername() {
        return SecurityContextHolder.getContext()
            .getAuthentication()
            .getName();
    }

    // sites accessibles par l'utilisateur connecté
    public List<Site> getAllSites() {
        String username = getCurrentUsername();
        return userSiteRepository
            .findAllByUserUsername(username)
            .stream()
            .map(userSite -> userSite.getSite())
            .toList();
    }

    // vérification de l'accès au site demandé
    public Site getSiteById(Long siteId) {
        String username = getCurrentUsername();
        return userSiteRepository
            .findByUserUsernameAndSiteId(username, siteId)
            .map(userSite -> userSite.getSite())
            .orElseThrow(() ->
                new AccessDeniedException(
                    "Accès non autorisé au site : " + siteId
                )
            );
    }
}