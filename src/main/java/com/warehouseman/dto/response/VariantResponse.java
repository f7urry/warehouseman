package com.warehouseman.dto.response;

import java.math.BigDecimal;

public record VariantResponse(Long id, Long itemId, String name, BigDecimal price, Integer qty, String attributes) {
}
