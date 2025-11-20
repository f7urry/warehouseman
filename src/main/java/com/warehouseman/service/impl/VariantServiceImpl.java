package com.warehouseman.service.impl;

import com.warehouseman.domain.Item;
import com.warehouseman.domain.Variant;
import com.warehouseman.dto.request.VariantRequest;
import com.warehouseman.dto.request.VariantUpdateRequest;
import com.warehouseman.repository.ItemRepository;
import com.warehouseman.repository.VariantRepository;
import com.warehouseman.service.VariantService;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class VariantServiceImpl implements VariantService {

    private final VariantRepository variantRepository;
    private final ItemRepository itemRepository;

    @Override
    public Variant create(VariantRequest request) {
        Item item = itemRepository.findById(request.getItemId())
            .orElseThrow(() -> new EntityNotFoundException("Item %d not found".formatted(request.getItemId())));
        Variant variant = new Variant(request.getName(), request.getPrice(), request.getStockQuantity(),
            request.getAttributes());
        variant.setItem(item);
        return variantRepository.save(variant);
    }

    @Transactional(readOnly = true)
    @Override
    public List<Variant> findAll() {
        return variantRepository.findAll();
    }

    @Transactional(readOnly = true)
    @Override
    public Variant findById(Long id) {
        return variantRepository.findById(id)
            .orElseThrow(() -> new EntityNotFoundException("Variant %d not found".formatted(id)));
    }

    @Override
    public Variant update(Long id, VariantUpdateRequest request) {
        Variant variant = findById(id);
        variant.setName(request.getName());
        variant.setPrice(request.getPrice());
        variant.setQty(request.getStockQuantity());
        variant.setAttributes(request.getAttributes());
        return variantRepository.save(variant);
    }

    @Override
    public void delete(Long id) {
        Variant variant = findById(id);
        variantRepository.delete(variant);
    }
}