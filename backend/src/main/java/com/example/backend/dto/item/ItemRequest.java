package com.example.backend.dto.item;

import com.example.backend.info.ItemCategory;
import com.example.backend.info.ItemStatus;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.web.multipart.MultipartFile;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ItemRequest {

    private String itemName;
    private String description;
    private ItemCategory category;
    private ItemStatus status;

    private Double latitude;
    private Double longitude;
    private String locationName;

    private MultipartFile image;

    private LocalDate eventDate;
}
