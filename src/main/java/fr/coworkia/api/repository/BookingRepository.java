package fr.coworkia.api.repository;

import fr.coworkia.api.entity.Booking;
import fr.coworkia.api.entity.Slot;
import org.springframework.data.jpa.repository.JpaRepository;
import java.time.LocalDate;
import java.util.List;

public interface BookingRepository extends JpaRepository<Booking, Long> {

    boolean existsByWorkspaceIdAndStartDateAndSlot(
        Long workspaceId,
        LocalDate startDate,
        Slot slot
    );

    List<Booking> findByStartDateAndSlot(
        LocalDate startDate,
        Slot slot
    );

    // récupère les réservations d'un utilisateur pour un site, triées par date décroissante puis par créneau croissant.
    List<Booking> findByUserUsernameAndWorkspaceZoneSiteIdOrderByStartDateDescSlotAsc(
        String username,
        Long siteId
    );

    // récupère toutes les réservations d'un site, triées par date croissante puis par créneau.
    List<Booking> findByWorkspaceZoneSiteIdOrderByStartDateAscSlotAsc(
        Long siteId
    );

    // compte les réservations d'un site pour une date et un créneau précis
    long countByWorkspaceZoneSiteIdAndStartDateAndSlot(
        Long siteId,
        LocalDate startDate,
        Slot slot
    );

    //compte les réservations sur une période donnée
    long countByWorkspaceZoneSiteIdAndStartDateBetween(
        Long siteId,
        LocalDate startDate,
        LocalDate endDate
    );

}