package fr.coworkia.api.repository;

import fr.coworkia.api.entity.Site;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SiteRepository extends JpaRepository<Site, Long> {

}