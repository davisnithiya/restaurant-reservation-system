package com.restaurant.dto;

import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
public class RestaurantDTO {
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

    public static RestaurantDTOBuilder builder() {
        return new RestaurantDTOBuilder();
    }

    public static class RestaurantDTOBuilder {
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

        public RestaurantDTOBuilder id(Long id) { this.id = id; return this; }
        public RestaurantDTOBuilder name(String name) { this.name = name; return this; }
        public RestaurantDTOBuilder description(String description) { this.description = description; return this; }
        public RestaurantDTOBuilder address(String address) { this.address = address; return this; }
        public RestaurantDTOBuilder phone(String phone) { this.phone = phone; return this; }
        public RestaurantDTOBuilder email(String email) { this.email = email; return this; }
        public RestaurantDTOBuilder totalTables(Integer totalTables) { this.totalTables = totalTables; return this; }
        public RestaurantDTOBuilder cuisine(String cuisine) { this.cuisine = cuisine; return this; }
        public RestaurantDTOBuilder openingTime(String openingTime) { this.openingTime = openingTime; return this; }
        public RestaurantDTOBuilder closingTime(String closingTime) { this.closingTime = closingTime; return this; }

        public RestaurantDTO build() {
            RestaurantDTO dto = new RestaurantDTO();
            dto.setId(id);
            dto.setName(name);
            dto.setDescription(description);
            dto.setAddress(address);
            dto.setPhone(phone);
            dto.setEmail(email);
            dto.setTotalTables(totalTables);
            dto.setCuisine(cuisine);
            dto.setOpeningTime(openingTime);
            dto.setClosingTime(closingTime);
            return dto;
        }
    }
}
