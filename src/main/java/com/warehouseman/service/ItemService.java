package com.warehouseman.service;

import com.warehouseman.domain.Item;
import com.warehouseman.dto.request.ItemRequest;

import java.util.List;

public interface ItemService {
    Item create(ItemRequest request);

    List<Item> findAll();

    Item findById(Long id);

    Item update(Long id, ItemRequest request);

    void delete(Long id);
}
