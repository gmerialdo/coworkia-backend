package fr.coworkia.api.service;

import fr.coworkia.api.entity.*;
import fr.coworkia.api.exception.BookingConflictException;
import fr.coworkia.api.repository.*;
import fr.coworkia.api.dto.WorkspaceAvailabilityResponse;
import fr.coworkia.api.dto.BookingResponse;
import fr.coworkia.api.dto.MyBookingResponse;
import fr.coworkia.api.dto.ManagerBookingResponse;
import fr.coworkia.api.dto.OccupancyResponse;
import fr.coworkia.api.dto.OccupancyHistoryResponse;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class BookingService {

    private final BookingRepository bookingRepository;
    private final UserRepository userRepository;
    private final UserSiteRepository userSiteRepository;
    private final WorkspaceRepository workspaceRepository;

    public BookingService(
        BookingRepository bookingRepository,
        UserRepository userRepository,
        UserSiteRepository userSiteRepository,
        WorkspaceRepository workspaceRepository
    ) {
        this.bookingRepository = bookingRepository;
        this.userRepository = userRepository;
        this.userSiteRepository = userSiteRepository;
        this.workspaceRepository = workspaceRepository;
    }

    @Transactional
    public Booking createBooking(
        String username,
        Long siteId,
        Long workspaceId,
        LocalDate startDate,
        Slot slot
    ) {
        // récupération de l'utilisateur
        User user = userRepository.findByUsername(username)
            .orElseThrow(() -> new EntityNotFoundException("Utilisateur introuvable."));
        // vérification du site
        UserSite userSite = userSiteRepository
            .findByUserUsernameAndSiteId(username, siteId)
            .orElseThrow(() ->  new AccessDeniedException("Vous n'êtes pas rattaché à ce site."));
        // vérification du rôle
        if (!"ROLE_USER".equals(userSite.getRole().getName())) {
            throw new AccessDeniedException("Seuls les utilisateurs peuvent effectuer une réservation.");
        }
        // vérification des données
        if (startDate == null || slot == null) {
            throw new IllegalArgumentException("La date et le créneau sont obligatoires.");
        }
        if (startDate.isBefore(LocalDate.now())) {
            throw new IllegalArgumentException("La date de réservation ne peut pas être passée.");
        }
        // vérification de l'espace
        Workspace workspace = workspaceRepository.findById(workspaceId)
            .orElseThrow(() -> new EntityNotFoundException("Espace introuvable."));
        // vérification de l'appartenance de l'espace au site
        if (!workspace.getZone().getSite().getId().equals(siteId)) {
            throw new IllegalArgumentException("Cet espace n'appartient pas au site demandé.");
        }
        // vérification de la disponibilité
        boolean alreadyBooked =
            bookingRepository.existsByWorkspaceIdAndStartDateAndSlot(
                workspaceId,
                startDate,
                slot
            );
        if (alreadyBooked) {
            throw new BookingConflictException("Cet espace est déjà réservé sur ce créneau.");
        }
        // création de la réservation
        Booking booking = new Booking();
        booking.setUser(user);
        booking.setWorkspace(workspace);
        booking.setStartDate(startDate);
        booking.setSlot(slot);
        try {
            return bookingRepository.saveAndFlush(booking);
        } catch (DataIntegrityViolationException exception) {
            throw new BookingConflictException("Cet espace vient d'être réservé par un autre utilisateur.");
        }
    }

    @Transactional(readOnly = true)
    public List<WorkspaceAvailabilityResponse> getAvailability(
        Long siteId,
        LocalDate startDate,
        Slot slot
    ) {
        if (startDate == null || slot == null) {
            throw new IllegalArgumentException("La date et le créneau sont obligatoires.");
        }
        // récupération des espaces du site
        List<Workspace> workspaces = workspaceRepository.findByZoneSiteId(siteId);
        // récupération des réservations du créneau
        Set<Long> bookedWorkspaceIds =
            bookingRepository.findByStartDateAndSlot(startDate, slot)
                .stream()
                .map(booking -> booking.getWorkspace().getId())
                .collect(Collectors.toSet());
        // réponse
        return workspaces.stream()
            .map(workspace -> new WorkspaceAvailabilityResponse(
                workspace.getId(),
                workspace.getZone().getId(),
                workspace.getCode(),
                !bookedWorkspaceIds.contains(workspace.getId())
            ))
            .toList();
    }

    @Transactional(readOnly = true)
    public List<MyBookingResponse> getMyBookings(String username, Long siteId) {
        if (!userSiteRepository.existsByUserUsernameAndSiteId(username, siteId)) {
            throw new AccessDeniedException("Vous n'êtes pas rattaché à ce site.");
        }
        return bookingRepository
            .findByUserUsernameAndWorkspaceZoneSiteIdOrderByStartDateDescSlotAsc(
                username,
                siteId
            )
            .stream()
            .map(booking -> new MyBookingResponse(
                booking.getId(),
                booking.getWorkspace().getZone().getSite().getName(),
                booking.getWorkspace().getZone().getName(),
                booking.getWorkspace().getCode(),
                booking.getStartDate(),
                booking.getSlot(),
                booking.getCreatedAt()
            ))
            .toList();
    }

    @Transactional(readOnly = true)
    public List<BookingResponse> getAllBookings() {
        return bookingRepository.findAll()
            .stream()
            .map(booking -> new BookingResponse(
                booking.getId(),
                booking.getWorkspace().getCode(),
                booking.getStartDate(),
                booking.getSlot()
            ))
            .toList();
    }

    @Transactional(readOnly = true)
    public List<ManagerBookingResponse> getManagerBookings(
        String username,
        Long siteId
    ) {
        // vérification du rattachement au site et récupération du rôle
        UserSite userSite = userSiteRepository
            .findByUserUsernameAndSiteId(username, siteId)
            .orElseThrow(() -> new AccessDeniedException("Vous n'êtes pas rattaché à ce site."));
        // vérification du rôle Manager
        if (!"ROLE_MANAGER".equals(userSite.getRole().getName())) {
            throw new AccessDeniedException("Seuls les managers peuvent consulter toutes les réservations.");
        }
        // récupération des réservations du site
        return bookingRepository
            .findByWorkspaceZoneSiteIdOrderByStartDateAscSlotAsc(siteId)
            .stream()
            .map(booking -> new ManagerBookingResponse(
                booking.getId(),
                booking.getUser().getUsername(),
                booking.getUser().getFirstName(),
                booking.getUser().getLastName(),
                booking.getWorkspace().getZone().getName(),
                booking.getWorkspace().getCode(),
                booking.getStartDate(),
                booking.getSlot()
            ))
            .toList();
    }

    @Transactional(readOnly = true)
    public OccupancyResponse getDailyOccupancy(
        String username,
        Long siteId,
        LocalDate date
    ) {
        // vérification du rattachement au site
        UserSite userSite = userSiteRepository
            .findByUserUsernameAndSiteId(username, siteId)
            .orElseThrow(() -> new AccessDeniedException("Vous n'êtes pas rattaché à ce site."));
        // vérification du rôle Manager
        if (!"ROLE_MANAGER".equals(userSite.getRole().getName())) {
            throw new AccessDeniedException("Seuls les managers peuvent consulter les statistiques.");
        }
        // vérification de la date
        if (date == null) {
            throw new IllegalArgumentException("La date est obligatoire.");
        }
        // nombre total d'espaces du site
        long totalWorkspaces = workspaceRepository.countByZoneSiteId(siteId);
        if (totalWorkspaces == 0) {
            throw new IllegalStateException("Aucun espace de travail n'est enregistré pour ce site.");
        }
        // nombre de réservations matin / après-midi
        long morningBookings = bookingRepository.countByWorkspaceZoneSiteIdAndStartDateAndSlot(siteId, date, Slot.MORNING);
        long afternoonBookings = bookingRepository.countByWorkspaceZoneSiteIdAndStartDateAndSlot(siteId, date, Slot.AFTERNOON);
        // calcul des taux
        double morningRate = (double) morningBookings / totalWorkspaces * 100;
        double afternoonRate = (double) afternoonBookings / totalWorkspaces * 100;
        double dailyRate = (morningRate + afternoonRate) / 2;
        return new OccupancyResponse(
            date,
            totalWorkspaces,
            morningBookings,
            morningRate,
            afternoonBookings,
            afternoonRate,
            dailyRate
        );
    }

    @Transactional(readOnly = true)
    public OccupancyHistoryResponse getOccupancyHistory(
        String username,
        Long siteId,
        LocalDate startDate,
        LocalDate endDate
    ) {
        if (startDate == null || endDate == null) {
            throw new IllegalArgumentException("Les dates de début et de fin sont obligatoires.");
        }
        if (endDate.isBefore(startDate)) {
            throw new IllegalArgumentException("La date de fin doit être postérieure à la date de début.");
        }
        long days = ChronoUnit.DAYS.between(startDate, endDate);
        if (days > 365) {
            throw new IllegalArgumentException("La période historique ne peut pas dépasser 365 jours.");
        }
        List<OccupancyResponse> history = startDate
            .datesUntil(endDate.plusDays(1))
            .map(date -> getDailyOccupancy(username, siteId, date))
            .toList();
        return new OccupancyHistoryResponse(
            siteId,
            startDate,
            endDate,
            history
        );
    }
}
