package fr.coworkia.api.repository;

import fr.coworkia.api.entity.UserSite;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserSiteRepository extends JpaRepository<UserSite, Long> {

    @EntityGraph(attributePaths = {"role"})
    Optional<UserSite> findByUserUsernameAndSiteId(
        String username,
        Long siteId
    );
}