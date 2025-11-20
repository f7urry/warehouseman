package com.warehouseman.service;

import com.warehouseman.domain.Variant;
import com.warehouseman.dto.request.VariantRequest;
import com.warehouseman.dto.request.VariantUpdateRequest;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

public interface VariantService {
    Variant create(VariantRequest request);

    @Transactional(readOnly = true)
    List<Variant> findAll();

    @Transactional(readOnly = true)
    Variant findById(Long id);

    Variant update(Long id, VariantUpdateRequest request);

    void delete(Long id);
}
