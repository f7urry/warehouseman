package com.warehouseman.service.impl;

import com.warehouseman.domain.Item;
import com.warehouseman.dto.request.ItemRequest;
import com.warehouseman.repository.ItemRepository;
import com.warehouseman.service.ItemService;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ItemServiceImpl implements ItemService {

    private final ItemRepository itemRepository;

    @Override
    public Item create(ItemRequest request) {
        Item item = new Item(request.getName(), request.getDescription());
        return itemRepository.save(item);
    }

    @Transactional(readOnly = true)
    @Override
    public List<Item> findAll() {
        return itemRepository.findAll();
    }

    @Transactional(readOnly = true)
    @Override
    public Item findById(Long id) {
        return itemRepository.findById(id)
            .orElseThrow(() -> new EntityNotFoundException("Item %d not found".formatted(id)));
    }

    @Override
    public Item update(Long id, ItemRequest request) {
        Item item = findById(id);
        item.setName(request.getName());
        item.setDescription(request.getDescription());
        return itemRepository.save(item);
    }

    @Override
    public void delete(Long id) {
        Item item = findById(id);
        itemRepository.delete(item);
    }
}
