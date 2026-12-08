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

    List<Booking> findByUserId(Long userId);

    List<Booking> findByUserUsernameOrderByStartDateDescSlotAsc(String username);

    List<Booking> findByStartDateGreaterThanEqual(LocalDate date);

    List<Booking> findByStartDateLessThanEqual(LocalDate date);
}