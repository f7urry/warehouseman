package com.warehouseman.service;

import com.warehouseman.dto.request.SellingRequest;
import com.warehouseman.dto.request.StockAdjustmentRequest;
import com.warehouseman.dto.response.SellingResponse;
import com.warehouseman.dto.response.VariantResponse;

public interface StockService {

    VariantResponse restock(Long variantId, StockAdjustmentRequest request);
    SellingResponse selling(SellingRequest request);
}
