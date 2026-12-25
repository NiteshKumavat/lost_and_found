package com.example.backend.controller;

import com.example.backend.dto.item.ItemRequest;
import com.example.backend.dto.item.ItemResponse;
import com.example.backend.dto.item.ItemUpdate;
import com.example.backend.info.ItemCategory;
import com.example.backend.info.ItemStatus;
import com.example.backend.service.ItemService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequestMapping("/api/items")
@RequiredArgsConstructor
public class ItemController {

    private final ItemService itemService;

    @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<ItemResponse> createItem(
            @RequestPart("item") ItemRequest itemRequest,
            @RequestPart(value = "image", required = false) MultipartFile image) {

        itemRequest.setImage(image);

        ItemResponse response = itemService.createItem(itemRequest);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    // Update Item
    @PutMapping("/{id}")
    public ResponseEntity<ItemResponse> updateItem(
            @PathVariable Long id,
            @RequestBody ItemUpdate itemUpdate) {

        return ResponseEntity.ok(itemService.updateItem(id, itemUpdate));
    }

    // Update Item Image
    @PatchMapping(
            value = "/{id}/image",
            consumes = MediaType.MULTIPART_FORM_DATA_VALUE
    )
    public ResponseEntity<ItemResponse> updateImage(
            @PathVariable Long id,
            @RequestPart("image") MultipartFile image) {

        return ResponseEntity.ok(itemService.updateImage(id, image));
    }

    // Get All Items By User
    @GetMapping("/user/{userId}")
    public ResponseEntity<List<ItemResponse>> getAllItemsByUser(
            @PathVariable Long userId) {

        return ResponseEntity.ok(
                itemService.getAllItemsByUser(userId)
        );
    }

    // Get Items By Category
    @GetMapping("/category/{category}")
    public ResponseEntity<List<ItemResponse>> getByCategory(
            @PathVariable ItemCategory category) {

        return ResponseEntity.ok(
                itemService.getByCategory(category)
        );
    }

    // Get Items By Category And Status
    @GetMapping("/filter")
    public ResponseEntity<List<ItemResponse>> getByCategoryAndStatus(
            @RequestParam ItemCategory category,
            @RequestParam ItemStatus status
    ) {

        return ResponseEntity.ok(
                itemService.getByCategoryAndStatus(category, status)
        );
    }

    // Search Items By Name
    @GetMapping("/search")
    public ResponseEntity<List<ItemResponse>> getByItemName(
            @RequestParam String name) {

        return ResponseEntity.ok(
                itemService.getByItemName(name)
        );
    }

    // Search Items By Location
    @GetMapping("/location")
    public ResponseEntity<List<ItemResponse>> getByLocation(
            @RequestParam String location) {

        return ResponseEntity.ok(
                itemService.getByLocation(location)
        );
    }

    // Get Item By ID
    @GetMapping("/{id}")
    public ResponseEntity<ItemResponse> getItemById(
            @PathVariable Long id) {

        return ResponseEntity.ok(itemService.getItemById(id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteItem(@PathVariable Long id) {

        itemService.deleteItem(id);

        return ResponseEntity.noContent().build();
    }
}
