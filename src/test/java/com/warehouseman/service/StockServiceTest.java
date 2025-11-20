package com.warehouseman.service;

import com.warehouseman.domain.Variant;
import com.warehouseman.dto.request.StockAdjustmentRequest;
import com.warehouseman.dto.response.VariantResponse;
import com.warehouseman.repository.VariantRepository;
import com.warehouseman.service.impl.StockServiceImpl;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.MockitoJUnitRunner;

import java.util.Optional;

import static org.junit.Assert.*;
import static org.mockito.Mockito.*;

@RunWith(MockitoJUnitRunner.class)
public class StockServiceTest {
    @Mock
    private VariantRepository variantRepository;

    @InjectMocks
    private StockServiceImpl stockService;

    @Test
    public void restockAddsQuantity() {
        Variant variant = new Variant();
        variant.setQty(5);
        when(variantRepository.findById(1L)).thenReturn(Optional.of(variant));
        when(variantRepository.save(any(Variant.class))).thenAnswer(invocation -> invocation.getArgument(0));
        StockAdjustmentRequest request = new StockAdjustmentRequest();
        request.setQuantity(4);

        VariantResponse result = stockService.restock(1L, request);

        assertEquals(Integer.valueOf(9), result.qty());
        verify(variantRepository).save(variant);
    }
}