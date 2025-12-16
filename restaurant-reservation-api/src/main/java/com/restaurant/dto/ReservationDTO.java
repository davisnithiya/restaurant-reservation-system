package com.restaurant.dto;

import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@NoArgsConstructor
@AllArgsConstructor
public class ReservationDTO {
    private Long id;
    private Long userId;
    private Long restaurantId;
    private Long tableId;
    private LocalDateTime reservationDateTime;
    private Integer numberOfGuests;
    private String status;
    private String specialRequests;
    private RestaurantDTO restaurant;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }

    public Long getRestaurantId() { return restaurantId; }
    public void setRestaurantId(Long restaurantId) { this.restaurantId = restaurantId; }

    public Long getTableId() { return tableId; }
    public void setTableId(Long tableId) { this.tableId = tableId; }

    public LocalDateTime getReservationDateTime() { return reservationDateTime; }
    public void setReservationDateTime(LocalDateTime reservationDateTime) { this.reservationDateTime = reservationDateTime; }

    public Integer getNumberOfGuests() { return numberOfGuests; }
    public void setNumberOfGuests(Integer numberOfGuests) { this.numberOfGuests = numberOfGuests; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getSpecialRequests() { return specialRequests; }
    public void setSpecialRequests(String specialRequests) { this.specialRequests = specialRequests; }

    public RestaurantDTO getRestaurant() { return restaurant; }
    public void setRestaurant(RestaurantDTO restaurant) { this.restaurant = restaurant; }

    public static ReservationDTOBuilder builder() {
        return new ReservationDTOBuilder();
    }

    public static class ReservationDTOBuilder {
        private Long id;
        private Long userId;
        private Long restaurantId;
        private Long tableId;
        private LocalDateTime reservationDateTime;
        private Integer numberOfGuests;
        private String status;
        private String specialRequests;
        private RestaurantDTO restaurant;

        public ReservationDTOBuilder id(Long id) { this.id = id; return this; }
        public ReservationDTOBuilder userId(Long userId) { this.userId = userId; return this; }
        public ReservationDTOBuilder restaurantId(Long restaurantId) { this.restaurantId = restaurantId; return this; }
        public ReservationDTOBuilder tableId(Long tableId) { this.tableId = tableId; return this; }
        public ReservationDTOBuilder reservationDateTime(LocalDateTime reservationDateTime) { this.reservationDateTime = reservationDateTime; return this; }
        public ReservationDTOBuilder numberOfGuests(Integer numberOfGuests) { this.numberOfGuests = numberOfGuests; return this; }
        public ReservationDTOBuilder status(String status) { this.status = status; return this; }
        public ReservationDTOBuilder specialRequests(String specialRequests) { this.specialRequests = specialRequests; return this; }
        public ReservationDTOBuilder restaurant(RestaurantDTO restaurant) { this.restaurant = restaurant; return this; }

        public ReservationDTO build() {
            ReservationDTO dto = new ReservationDTO();
            dto.setId(id);
            dto.setUserId(userId);
            dto.setRestaurantId(restaurantId);
            dto.setTableId(tableId);
            dto.setReservationDateTime(reservationDateTime);
            dto.setNumberOfGuests(numberOfGuests);
            dto.setStatus(status);
            dto.setSpecialRequests(specialRequests);
            dto.setRestaurant(restaurant);
            return dto;
        }
    }
}
