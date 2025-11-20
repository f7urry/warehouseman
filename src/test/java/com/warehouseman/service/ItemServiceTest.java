package com.warehouseman.service;

import com.warehouseman.domain.Item;
import com.warehouseman.dto.request.ItemRequest;
import com.warehouseman.repository.ItemRepository;
import com.warehouseman.service.impl.ItemServiceImpl;
import jakarta.persistence.EntityNotFoundException;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.MockitoJUnitRunner;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.Assert.*;
import static org.mockito.Mockito.*;

@RunWith(MockitoJUnitRunner.class)
public class ItemServiceTest {

    @Mock
    private ItemRepository itemRepository;

    @InjectMocks
    private ItemServiceImpl itemService;

    @Test
    public void createItem() {
        ItemRequest request = new ItemRequest();
        request.setName("Iphone");
        request.setDescription("Pro Max");
        when(itemRepository.save(any(Item.class))).thenAnswer(invocation -> invocation.getArgument(0));

        Item created = itemService.create(request);

        assertEquals("Iphone",created.getName());
        assertEquals("Pro Max",created.getDescription());
        verify(itemRepository).save(any(Item.class));
    }

    @Test
    public void returnAllItem() {
        List<Item> items = Arrays.asList(new Item("Iphone", "Pro Max"), new Item("Samsung", "Fold"));
        when(itemRepository.findAll()).thenReturn(items);

        List<Item> result = itemService.findAll();

        assertEquals(2, result.size());
        assertSame(items, result);
        verify(itemRepository).findAll();
    }

    @Test
    public void returnFoundItem() {
        Item stored = new Item("Boots", "winter");
        when(itemRepository.findById(10L)).thenReturn(Optional.of(stored));

        Item result = itemService.findById(10L);

        assertSame(stored, result);
        verify(itemRepository).findById(10L);
    }

    @Test(expected = EntityNotFoundException.class)
    public void throwNotFoundItem() {
        when(itemRepository.findById(99L)).thenReturn(Optional.empty());

        itemService.findById(99L);
    }

    @Test
    public void updateItem() {
        Item stored = new Item("Samsung", "Fold");
        stored.setId(5L);
        ItemRequest request = new ItemRequest();
        request.setName("Iphone");
        request.setDescription("Pro Max");
        when(itemRepository.findById(5L)).thenReturn(Optional.of(stored));
        when(itemRepository.save(any(Item.class))).thenAnswer(invocation -> invocation.getArgument(0));

        Item updated = itemService.update(5L, request);

        assertEquals("Iphone", updated.getName());
        assertEquals("Pro Max", updated.getDescription());
        verify(itemRepository).save(stored);
    }

    @Test
    public void deleteItem() {
        Item stored = new Item("Samsung", "Fold");
        when(itemRepository.findById(7L)).thenReturn(Optional.of(stored));

        itemService.delete(7L);

        verify(itemRepository).delete(stored);
    }
}