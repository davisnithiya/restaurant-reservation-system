package com.restaurant.dto;

import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
public class AvailabilityDTO {
    private Long tableId;
    private Integer capacity;
    private String tableNumber;
    private boolean available;

    public Long getTableId() { return tableId; }
    public void setTableId(Long tableId) { this.tableId = tableId; }

    public Integer getCapacity() { return capacity; }
    public void setCapacity(Integer capacity) { this.capacity = capacity; }

    public String getTableNumber() { return tableNumber; }
    public void setTableNumber(String tableNumber) { this.tableNumber = tableNumber; }

    public boolean isAvailable() { return available; }
    public void setAvailable(boolean available) { this.available = available; }

    public static AvailabilityDTOBuilder builder() {
        return new AvailabilityDTOBuilder();
    }

    public static class AvailabilityDTOBuilder {
        private Long tableId;
        private Integer capacity;
        private String tableNumber;
        private boolean available;

        public AvailabilityDTOBuilder tableId(Long tableId) {
            this.tableId = tableId;
            return this;
        }

        public AvailabilityDTOBuilder capacity(Integer capacity) {
            this.capacity = capacity;
            return this;
        }

        public AvailabilityDTOBuilder tableNumber(String tableNumber) {
            this.tableNumber = tableNumber;
            return this;
        }

        public AvailabilityDTOBuilder available(boolean available) {
            this.available = available;
            return this;
        }

        public AvailabilityDTO build() {
            AvailabilityDTO dto = new AvailabilityDTO();
            dto.setTableId(tableId);
            dto.setCapacity(capacity);
            dto.setTableNumber(tableNumber);
            dto.setAvailable(available);
            return dto;
        }
    }
}
