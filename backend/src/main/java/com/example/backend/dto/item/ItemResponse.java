package com.example.backend.dto.item;

import com.example.backend.info.ItemCategory;
import com.example.backend.info.ItemStatus;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.RequiredArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@RequiredArgsConstructor
public class ItemResponse {
    private Long id;
    private String itemName;
    private String description;
    private ItemCategory category;
    private ItemStatus status;
    private Double latitude;
    private Double longitude;
    private String locationName;
    private String imageUrl;
    private LocalDate eventDate;
    private Long userId;
    private LocalDateTime createdAt;

    public ItemResponse(Long id, String itemName, String description, ItemCategory category, ItemStatus status, Double latitude, Double longitude, String locationName, String imageUrl, LocalDate eventDate) {

    }
}
