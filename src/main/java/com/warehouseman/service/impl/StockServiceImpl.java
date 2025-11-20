package com.warehouseman.service.impl;

import com.warehouseman.domain.Variant;
import com.warehouseman.dto.request.SellingRequest;
import com.warehouseman.dto.request.StockAdjustmentRequest;
import com.warehouseman.dto.response.SellingResponse;
import com.warehouseman.dto.response.VariantResponse;
import com.warehouseman.repository.VariantRepository;
import com.warehouseman.service.StockService;
import com.warehouseman.service.mapper.ItemMapper;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;

@Service
@RequiredArgsConstructor
public class StockServiceImpl implements StockService {
    
    private final VariantRepository variantRepository;
    
    @Override
    @Transactional
    public VariantResponse restock(Long variantId, StockAdjustmentRequest request) {
        Variant variant = variantRepository.findById(variantId)
            .orElseThrow(() -> new EntityNotFoundException("Variant %d not found".formatted(variantId)));
        variant.setQty(variant.getQty() + request.getQuantity());
        return ItemMapper.toVariantResponse(variantRepository.save(variant));
    }

    @Override
    @Transactional
    public SellingResponse selling(SellingRequest request) {
        Variant variant = variantRepository.findById(request.getVariantId())
            .orElseThrow(() -> new EntityNotFoundException("Variant %d not found".formatted(request.getVariantId())));
        
        int remaining = variant.getQty() - request.getQty();
        if (remaining < 0) {
            throw new IllegalArgumentException("Cannot sell more units than available in stock");
        }
        variant.setQty(remaining);
        variantRepository.save(variant);
        
        return ItemMapper.toSellingResponse(variant, variant.getPrice().multiply(new BigDecimal(request.getQty())));
    }
}
