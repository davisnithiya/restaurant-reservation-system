package com.restaurant.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@jakarta.persistence.Table(name = "reservations")
@NoArgsConstructor
@AllArgsConstructor
public class Reservation {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "restaurant_id", nullable = false)
    private Restaurant restaurant;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "table_id", nullable = false)
    private Table table;

    @Column(nullable = false)
    private LocalDateTime reservationDateTime;

    @Column(nullable = false)
    private Integer numberOfGuests;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private ReservationStatus status = ReservationStatus.PENDING;

    @Column(columnDefinition = "TEXT")
    private String specialRequests;

    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt = LocalDateTime.now();

    @Column(nullable = false)
    private LocalDateTime updatedAt = LocalDateTime.now();

    public enum ReservationStatus {
        PENDING, CONFIRMED, CANCELLED, COMPLETED
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }

    public Restaurant getRestaurant() { return restaurant; }
    public void setRestaurant(Restaurant restaurant) { this.restaurant = restaurant; }

    public Table getTable() { return table; }
    public void setTable(Table table) { this.table = table; }

    public LocalDateTime getReservationDateTime() { return reservationDateTime; }
    public void setReservationDateTime(LocalDateTime reservationDateTime) { this.reservationDateTime = reservationDateTime; }

    public Integer getNumberOfGuests() { return numberOfGuests; }
    public void setNumberOfGuests(Integer numberOfGuests) { this.numberOfGuests = numberOfGuests; }

    public ReservationStatus getStatus() { return status; }
    public void setStatus(ReservationStatus status) { this.status = status; }

    public String getSpecialRequests() { return specialRequests; }
    public void setSpecialRequests(String specialRequests) { this.specialRequests = specialRequests; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }

    public static ReservationBuilder builder() {
        return new ReservationBuilder();
    }

    public static class ReservationBuilder {
        private Long id;
        private User user;
        private Restaurant restaurant;
        private Table table;
        private LocalDateTime reservationDateTime;
        private Integer numberOfGuests;
        private ReservationStatus status;
        private String specialRequests;
        private LocalDateTime createdAt;
        private LocalDateTime updatedAt;

        public ReservationBuilder id(Long id) { this.id = id; return this; }
        public ReservationBuilder user(User user) { this.user = user; return this; }
        public ReservationBuilder restaurant(Restaurant restaurant) { this.restaurant = restaurant; return this; }
        public ReservationBuilder table(Table table) { this.table = table; return this; }
        public ReservationBuilder reservationDateTime(LocalDateTime reservationDateTime) { this.reservationDateTime = reservationDateTime; return this; }
        public ReservationBuilder numberOfGuests(Integer numberOfGuests) { this.numberOfGuests = numberOfGuests; return this; }
        public ReservationBuilder status(ReservationStatus status) { this.status = status; return this; }
        public ReservationBuilder specialRequests(String specialRequests) { this.specialRequests = specialRequests; return this; }
        public ReservationBuilder createdAt(LocalDateTime createdAt) { this.createdAt = createdAt; return this; }
        public ReservationBuilder updatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; return this; }

        public Reservation build() {
            Reservation reservation = new Reservation();
            reservation.setId(id);
            reservation.setUser(user);
            reservation.setRestaurant(restaurant);
            reservation.setTable(table);
            reservation.setReservationDateTime(reservationDateTime);
            reservation.setNumberOfGuests(numberOfGuests);
            reservation.setStatus(status != null ? status : ReservationStatus.PENDING);
            reservation.setSpecialRequests(specialRequests);
            reservation.setCreatedAt(createdAt);
            reservation.setUpdatedAt(updatedAt);
            return reservation;
        }
    }
}
