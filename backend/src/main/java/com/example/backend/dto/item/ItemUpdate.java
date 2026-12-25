package com.example.backend.dto.item;

import com.example.backend.info.ItemCategory;
import com.example.backend.info.ItemStatus;
import lombok.Data;
import org.springframework.web.multipart.MultipartFile;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
public class ItemUpdate {

    private String itemName;
    private String description;
    private ItemCategory category;
    private ItemStatus status;

    private Double latitude;
    private Double longitude;
    private String locationName;

    private LocalDate eventDate;
}
