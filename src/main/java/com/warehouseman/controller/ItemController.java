package com.warehouseman.controller;

import com.warehouseman.dto.request.ItemRequest;
import com.warehouseman.dto.response.ItemResponse;
import com.warehouseman.service.ItemService;
import com.warehouseman.service.mapper.ItemMapper;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/items")
@RequiredArgsConstructor
public class ItemController {

    private final ItemService itemService;

    @PostMapping
    public ItemResponse create(@Valid @RequestBody ItemRequest request) {
        return ItemMapper.toItemResponse(itemService.create(request));
    }

    @GetMapping
    public List<ItemResponse> findAll() {
        return itemService.findAll().stream()
            .map(ItemMapper::toItemResponse)
            .toList();
    }

    @GetMapping("/{id}")
    public ItemResponse findById(@PathVariable("id") Long id) {
        return ItemMapper.toItemResponse(itemService.findById(id));
    }

    @PutMapping("/{id}")
    public ItemResponse update(@PathVariable("id") Long id, @Valid @RequestBody ItemRequest request) {
        return ItemMapper.toItemResponse(itemService.update(id, request));
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable("id") Long id) {
        itemService.delete(id);
    }
}
