package com.restaurant.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

@Entity
@jakarta.persistence.Table(name = "restaurants")
@NoArgsConstructor
@AllArgsConstructor
public class Restaurant {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(columnDefinition = "TEXT")
    private String description;

    @Column(nullable = false)
    private String address;

    @Column(nullable = false)
    private String phone;

    @Column(nullable = false)
    private String email;

    @Column(nullable = false)
    private Integer totalTables = 0;

    @Column(nullable = false)
    private String cuisine;

    @Column(name = "opening_time")
    private String openingTime;

    @Column(name = "closing_time")
    private String closingTime;

    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt = LocalDateTime.now();

    @Column(nullable = false)
    private LocalDateTime updatedAt = LocalDateTime.now();

    @OneToMany(mappedBy = "restaurant", cascade = CascadeType.ALL, orphanRemoval = true)
    private Set<Table> tables = new HashSet<>();

    @OneToMany(mappedBy = "restaurant", cascade = CascadeType.ALL, orphanRemoval = true)
    private Set<Reservation> reservations = new HashSet<>();

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public Integer getTotalTables() { return totalTables; }
    public void setTotalTables(Integer totalTables) { this.totalTables = totalTables; }

    public String getCuisine() { return cuisine; }
    public void setCuisine(String cuisine) { this.cuisine = cuisine; }

    public String getOpeningTime() { return openingTime; }
    public void setOpeningTime(String openingTime) { this.openingTime = openingTime; }

    public String getClosingTime() { return closingTime; }
    public void setClosingTime(String closingTime) { this.closingTime = closingTime; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }

    public Set<Table> getTables() { return tables; }
    public void setTables(Set<Table> tables) { this.tables = tables; }

    public Set<Reservation> getReservations() { return reservations; }
    public void setReservations(Set<Reservation> reservations) { this.reservations = reservations; }

    public static RestaurantBuilder builder() {
        return new RestaurantBuilder();
    }

    public static class RestaurantBuilder {
        private Long id;
        private String name;
        private String description;
        private String address;
        private String phone;
        private String email;
        private Integer totalTables;
        private String cuisine;
        private String openingTime;
        private String closingTime;
        private LocalDateTime createdAt;
        private LocalDateTime updatedAt;
        private Set<Table> tables;
        private Set<Reservation> reservations;

        public RestaurantBuilder id(Long id) { this.id = id; return this; }
        public RestaurantBuilder name(String name) { this.name = name; return this; }
        public RestaurantBuilder description(String description) { this.description = description; return this; }
        public RestaurantBuilder address(String address) { this.address = address; return this; }
        public RestaurantBuilder phone(String phone) { this.phone = phone; return this; }
        public RestaurantBuilder email(String email) { this.email = email; return this; }
        public RestaurantBuilder totalTables(Integer totalTables) { this.totalTables = totalTables; return this; }
        public RestaurantBuilder cuisine(String cuisine) { this.cuisine = cuisine; return this; }
        public RestaurantBuilder openingTime(String openingTime) { this.openingTime = openingTime; return this; }
        public RestaurantBuilder closingTime(String closingTime) { this.closingTime = closingTime; return this; }
        public RestaurantBuilder createdAt(LocalDateTime createdAt) { this.createdAt = createdAt; return this; }
        public RestaurantBuilder updatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; return this; }
        public RestaurantBuilder tables(Set<Table> tables) { this.tables = tables; return this; }
        public RestaurantBuilder reservations(Set<Reservation> reservations) { this.reservations = reservations; return this; }

        public Restaurant build() {
            Restaurant restaurant = new Restaurant();
            restaurant.setId(id);
            restaurant.setName(name);
            restaurant.setDescription(description);
            restaurant.setAddress(address);
            restaurant.setPhone(phone);
            restaurant.setEmail(email);
            restaurant.setTotalTables(totalTables);
            restaurant.setCuisine(cuisine);
            restaurant.setOpeningTime(openingTime);
            restaurant.setClosingTime(closingTime);
            restaurant.setCreatedAt(createdAt);
            restaurant.setUpdatedAt(updatedAt);
            restaurant.setTables(tables != null ? tables : new HashSet<>());
            restaurant.setReservations(reservations != null ? reservations : new HashSet<>());
            return restaurant;
        }
    }
}
