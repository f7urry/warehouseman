package com.warehouseman.controller;

import com.warehouseman.dto.request.SellingRequest;
import com.warehouseman.dto.request.StockAdjustmentRequest;
import com.warehouseman.dto.response.SellingResponse;
import com.warehouseman.dto.response.VariantResponse;
import com.warehouseman.service.StockService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/stock")
@RequiredArgsConstructor
public class StockController {
    private final StockService stockService;
    
    @PostMapping("/{variantId}/adjust")
    public VariantResponse restock(@PathVariable("variantId") Long variantId, @Valid @RequestBody StockAdjustmentRequest request) {
        return stockService.restock(variantId, request);
    }

    @PostMapping("/selling")
    @ResponseStatus(HttpStatus.ACCEPTED)
    public SellingResponse sell(@Valid @RequestBody SellingRequest request) {
        return stockService.selling(request);
    }
}
