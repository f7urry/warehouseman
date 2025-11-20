package com.warehouseman.service.mapper;

import com.warehouseman.domain.Item;
import com.warehouseman.domain.Variant;
import com.warehouseman.dto.response.ItemResponse;
import com.warehouseman.dto.response.SellingResponse;
import com.warehouseman.dto.response.VariantResponse;

import java.math.BigDecimal;
import java.util.List;

public final class ItemMapper {

    private ItemMapper() {
    }

    public static ItemResponse toItemResponse(Item item) {
        List<VariantResponse> stocks = item.getVariants().stream()
            .map(ItemMapper::toVariantResponse)
            .toList();
        return new ItemResponse(
            item.getId(),
            item.getName(),
            item.getDescription(),
            stocks
        );
    }

    public static VariantResponse toVariantResponse(Variant variant) {
        Long itemId = variant.getItem() != null ? variant.getItem().getId() : null;
        return new VariantResponse(
            variant.getId(), 
            itemId, 
            variant.getName(), 
            variant.getPrice(),
            variant.getQty(), 
            variant.getAttributes()
        );
    } 
    public static SellingResponse toSellingResponse(Variant variant, BigDecimal total) {
        Long itemId = variant.getItem() != null ? variant.getItem().getId() : null;
        return new SellingResponse(
            variant.getId(), 
            itemId, 
            variant.getName(), 
            variant.getPrice(),
            variant.getQty(), 
            variant.getAttributes(),
            total
        );
    }
}
