package com.restaurant.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

@Entity
@jakarta.persistence.Table(name = "tables")
@NoArgsConstructor
@AllArgsConstructor
public class Table {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "restaurant_id", nullable = false)
    private Restaurant restaurant;

    @Column(nullable = false)
    private String tableNumber;

    @Column(nullable = false)
    private Integer capacity;

    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt = LocalDateTime.now();

    @Column(nullable = false)
    private LocalDateTime updatedAt = LocalDateTime.now();

    @OneToMany(mappedBy = "table", cascade = CascadeType.ALL, orphanRemoval = true)
    private Set<Reservation> reservations = new HashSet<>();

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Restaurant getRestaurant() { return restaurant; }
    public void setRestaurant(Restaurant restaurant) { this.restaurant = restaurant; }

    public String getTableNumber() { return tableNumber; }
    public void setTableNumber(String tableNumber) { this.tableNumber = tableNumber; }

    public Integer getCapacity() { return capacity; }
    public void setCapacity(Integer capacity) { this.capacity = capacity; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }

    public Set<Reservation> getReservations() { return reservations; }
    public void setReservations(Set<Reservation> reservations) { this.reservations = reservations; }

    public static TableBuilder builder() {
        return new TableBuilder();
    }

    public static class TableBuilder {
        private Long id;
        private Restaurant restaurant;
        private String tableNumber;
        private Integer capacity;
        private LocalDateTime createdAt;
        private LocalDateTime updatedAt;
        private Set<Reservation> reservations;

        public TableBuilder id(Long id) { this.id = id; return this; }
        public TableBuilder restaurant(Restaurant restaurant) { this.restaurant = restaurant; return this; }
        public TableBuilder tableNumber(String tableNumber) { this.tableNumber = tableNumber; return this; }
        public TableBuilder capacity(Integer capacity) { this.capacity = capacity; return this; }
        public TableBuilder createdAt(LocalDateTime createdAt) { this.createdAt = createdAt; return this; }
        public TableBuilder updatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; return this; }
        public TableBuilder reservations(Set<Reservation> reservations) { this.reservations = reservations; return this; }

        public Table build() {
            Table table = new Table();
            table.setId(id);
            table.setRestaurant(restaurant);
            table.setTableNumber(tableNumber);
            table.setCapacity(capacity);
            table.setCreatedAt(createdAt);
            table.setUpdatedAt(updatedAt);
            table.setReservations(reservations != null ? reservations : new HashSet<>());
            return table;
        }
    }
}
