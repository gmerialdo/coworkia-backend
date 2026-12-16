package fr.coworkia.api.repository;

import fr.coworkia.api.entity.UserSite;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface UserSiteRepository extends JpaRepository<UserSite, Long> {

    @EntityGraph(attributePaths = {"role", "site"})
    List<UserSite> findAllByUserUsername(String username);

    @EntityGraph(attributePaths = {"role", "site"})
    Optional<UserSite> findByUserUsernameAndSiteId(
        String username,
        Long siteId
    );

    boolean existsByUserUsernameAndSiteId(
        String username,
        Long siteId
    );
}