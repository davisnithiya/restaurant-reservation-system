package com.restaurant.service;

import com.restaurant.dto.ReservationDTO;
import com.restaurant.entity.Reservation;
import com.restaurant.entity.Restaurant;
import com.restaurant.entity.Table;
import com.restaurant.entity.User;
import com.restaurant.repository.ReservationRepository;
import com.restaurant.repository.RestaurantRepository;
import com.restaurant.repository.TableRepository;
import com.restaurant.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ReservationService {
    
    @Autowired
    private ReservationRepository reservationRepository;
    
    @Autowired
    private UserRepository userRepository;
    
    @Autowired
    private RestaurantRepository restaurantRepository;
    
    @Autowired
    private TableRepository tableRepository;
    
    @Autowired
    private AvailabilityService availabilityService;

    private static final long RESERVATION_DURATION_HOURS = 2;

    public ReservationDTO createReservation(ReservationDTO dto, String userEmail) {
        User user = userRepository.findByEmail(userEmail)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Restaurant restaurant = restaurantRepository.findById(dto.getRestaurantId())
                .orElseThrow(() -> new RuntimeException("Restaurant not found"));

        Table table = tableRepository.findById(dto.getTableId())
                .orElseThrow(() -> new RuntimeException("Table not found"));

        // Check availability
        LocalDateTime endTime = dto.getReservationDateTime().plusHours(RESERVATION_DURATION_HOURS);
        List<Reservation> conflicts = reservationRepository.findConflictingReservations(
                table.getId(),
                dto.getReservationDateTime(),
                endTime
        );

        if (!conflicts.isEmpty()) {
            throw new RuntimeException("Table is not available for the selected time");
        }

        Reservation reservation = Reservation.builder()
                .user(user)
                .restaurant(restaurant)
                .table(table)
                .reservationDateTime(dto.getReservationDateTime())
                .numberOfGuests(dto.getNumberOfGuests())
                .specialRequests(dto.getSpecialRequests())
                .status(Reservation.ReservationStatus.CONFIRMED) // Auto-confirm if available
                .build();

        reservation = reservationRepository.save(reservation);
        // log.info("Reservation created: {} for user: {}", reservation.getId(), userEmail);
        return mapToDTO(reservation);
    }

    public List<ReservationDTO> getUserReservations(String userEmail) {
        User user = userRepository.findByEmail(userEmail)
                .orElseThrow(() -> new RuntimeException("User not found"));

        return reservationRepository.findByUserId(user.getId()).stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    public ReservationDTO getReservationById(Long id) {
        Reservation reservation = reservationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Reservation not found"));
        return mapToDTO(reservation);
    }

    public ReservationDTO updateReservationStatus(Long id, String status) {
        Reservation reservation = reservationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Reservation not found"));

        try {
            reservation.setStatus(Reservation.ReservationStatus.valueOf(status));
            reservation = reservationRepository.save(reservation);
            // log.info("Reservation {} status updated to {}", id, status);
            return mapToDTO(reservation);
        } catch (IllegalArgumentException e) {
            throw new RuntimeException("Invalid status: " + status);
        }
    }

    public void cancelReservation(Long id) {
        Reservation reservation = reservationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Reservation not found"));

        reservation.setStatus(Reservation.ReservationStatus.CANCELLED);
        reservationRepository.save(reservation);
        // log.info("Reservation {} cancelled", id);
    }

    private ReservationDTO mapToDTO(Reservation reservation) {
        return ReservationDTO.builder()
                .id(reservation.getId())
                .userId(reservation.getUser().getId())
                .restaurantId(reservation.getRestaurant().getId())
                .tableId(reservation.getTable().getId())
                .reservationDateTime(reservation.getReservationDateTime())
                .numberOfGuests(reservation.getNumberOfGuests())
                .status(reservation.getStatus().toString())
                .specialRequests(reservation.getSpecialRequests())
                .build();
    }
}
