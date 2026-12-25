package com.example.backend.repository;

import com.example.backend.info.ItemCategory;
import com.example.backend.info.ItemStatus;
import com.example.backend.model.Item;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ItemRepository extends JpaRepository<Item, Long> {
    List<Item> findByUserId(Long userId);
    List<Item> findByCategory(ItemCategory category);
    List<Item> findByCategoryAndStatus(ItemCategory category, ItemStatus status);
    List<Item> findByItemNameContainingIgnoreCase(String itemName);
    List<Item> findByLocationNameContainingIgnoreCase(String location);
}
