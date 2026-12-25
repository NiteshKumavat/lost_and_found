package com.example.backend.service;

import com.example.backend.dto.item.ItemRequest;
import com.example.backend.dto.item.ItemResponse;
import com.example.backend.dto.item.ItemUpdate;
import com.example.backend.info.ItemCategory;
import com.example.backend.info.ItemStatus;
import com.example.backend.model.Item;
import com.example.backend.model.User;
import com.example.backend.repository.ItemRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ItemService {

    private final ItemRepository itemRepository;
    private final ImageService imageService;
    private final AuthService authService;


    private ItemResponse mapToResponse(Item item) {

        return new ItemResponse(
                item.getId(),
                item.getItemName(),
                item.getDescription(),
                item.getCategory(),
                item.getStatus(),
                item.getLatitude(),
                item.getLongitude(),
                item.getLocationName(),
                item.getImageUrl(),
                item.getEventDate()
        );
    }
    public ItemResponse createItem(ItemRequest itemRequest){
        Item item = new Item();
        item.setItemName(itemRequest.getItemName());
        item.setDescription(itemRequest.getDescription());
        item.setCategory(itemRequest.getCategory());
        item.setStatus(itemRequest.getStatus());

        item.setLatitude(itemRequest.getLatitude());
        item.setLongitude(itemRequest.getLongitude());
        item.setLocationName(itemRequest.getLocationName());

        item.setEventDate(itemRequest.getEventDate());

        if(itemRequest.getImage() != null && !itemRequest.getImage().isEmpty()){
            String url = imageService.uploadImage(itemRequest.getImage());
            item.setImageUrl(url);
        }

        item.setUser(authService.getCurrentUser());

        Item savedItem = itemRepository.save(item);

        return mapToResponse(savedItem);
    }

    public ItemResponse updateItem(Long id, ItemUpdate itemUpdate){
        Item item = itemRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Item not found"));

        User user = authService.getCurrentUser();

        if(!item.getUser().getId().equals(user.getId())) throw new RuntimeException("Invalid user");

        item.setItemName(itemUpdate.getItemName());
        item.setDescription(itemUpdate.getDescription());
        item.setCategory(itemUpdate.getCategory());
        item.setStatus(itemUpdate.getStatus());

        item.setLatitude(itemUpdate.getLatitude());
        item.setLongitude(itemUpdate.getLongitude());
        item.setLocationName(itemUpdate.getLocationName());

        item.setEventDate(itemUpdate.getEventDate());

        Item savedItem = itemRepository.save(item);

        return mapToResponse(savedItem);

    }

    public ItemResponse updateImage(Long id, MultipartFile image) {

        Item item = itemRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Item not found"));

        User user = authService.getCurrentUser();

        if(!item.getUser().getId().equals(user.getId())) throw new RuntimeException("Invalid user");

        if (image == null || image.isEmpty()) {
            throw new RuntimeException("Image is required");
        }

        String url = imageService.uploadImage(image);

        item.setImageUrl(url);

        Item savedItem = itemRepository.save(item);

        return mapToResponse(savedItem);
    }

    public List<ItemResponse> getAllItemsByUser(Long id){
        List<Item> items = itemRepository.findByUserId(id);

        return items.stream()
                .map(this::mapToResponse)
                .toList();
    }

    public List<ItemResponse> getByCategory(ItemCategory itemCategory){
        List<Item> items = itemRepository.findByCategory(itemCategory);

        return items.stream()
                .map(this::mapToResponse)
                .toList();
    }

    public List<ItemResponse> getByCategoryAndStatus(ItemCategory itemCategory, ItemStatus itemStatus){
        List<Item> items = itemRepository.findByCategoryAndStatus(itemCategory, itemStatus);

        return items.stream()
                .map(this::mapToResponse)
                .toList();
    }

    public List<ItemResponse> getByItemName(String itemName){
        List<Item> items = itemRepository.findByItemNameContainingIgnoreCase(itemName);

        return items.stream()
                .map(this::mapToResponse)
                .toList();
    }

    public List<ItemResponse> getByLocation(String location) {
        List<Item> items = itemRepository.findByLocationNameContainingIgnoreCase(location);

        return items.stream()
                .map(this::mapToResponse)
                .toList();
    }

    public ItemResponse getItemById(Long id){
        Item item = itemRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Item not found"));

        return mapToResponse(item);
    }

    public void deleteItem(Long id){
        Item item = itemRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Item not found"));

        User user = authService.getCurrentUser();

        if (!item.getUser().getId().equals(user.getId())) {
            throw new RuntimeException("Unauthorized to delete this item");
        }

        itemRepository.delete(item);
    }
}
