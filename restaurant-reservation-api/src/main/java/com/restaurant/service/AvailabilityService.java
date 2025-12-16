package com.restaurant.service;

import com.restaurant.dto.AvailabilityDTO;
import com.restaurant.entity.Reservation;
import com.restaurant.entity.Table;
import com.restaurant.repository.ReservationRepository;
import com.restaurant.repository.TableRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Slf4j
public class AvailabilityService {
    
    @Autowired
    private TableRepository tableRepository;
    
    @Autowired
    private ReservationRepository reservationRepository;

    private static final long RESERVATION_DURATION_HOURS = 2;

    public List<AvailabilityDTO> checkAvailability(Long restaurantId, LocalDateTime reservationDateTime, Integer numberOfGuests) {
        List<Table> tables = tableRepository.findByRestaurantIdAndCapacityGreaterThanEqual(restaurantId, numberOfGuests);

        LocalDateTime endTime = reservationDateTime.plusHours(RESERVATION_DURATION_HOURS);

        return tables.stream()
                .map(table -> {
                    List<Reservation> conflicts = reservationRepository.findConflictingReservations(
                            table.getId(),
                            reservationDateTime,
                            endTime
                    );
                    boolean available = conflicts.isEmpty();

                    return AvailabilityDTO.builder()
                            .tableId(table.getId())
                            .capacity(table.getCapacity())
                            .tableNumber(table.getTableNumber())
                            .available(available)
                            .build();
                })
                .toList();
    }
}
