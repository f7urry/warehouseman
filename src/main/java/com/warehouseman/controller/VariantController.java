package com.warehouseman.controller;

import com.warehouseman.dto.request.VariantRequest;
import com.warehouseman.dto.request.VariantUpdateRequest;
import com.warehouseman.dto.response.VariantResponse;
import com.warehouseman.service.VariantService;
import com.warehouseman.service.mapper.ItemMapper;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/variants")
@RequiredArgsConstructor
public class VariantController {

    private final VariantService variantService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public VariantResponse create(@Valid @RequestBody VariantRequest request) {
        return ItemMapper.toVariantResponse(variantService.create(request));
    }

    @GetMapping
    public List<VariantResponse> findAll() {
        return variantService.findAll().stream()
            .map(ItemMapper::toVariantResponse)
            .toList();
    }

    @GetMapping("/{id}")
    public VariantResponse findById(@PathVariable("id") Long id) {
        return ItemMapper.toVariantResponse(variantService.findById(id));
    }

    @PutMapping("/{id}")
    public VariantResponse update(@PathVariable("id") Long id, @Valid @RequestBody VariantUpdateRequest request) {
        return ItemMapper.toVariantResponse(variantService.update(id, request));
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable("id") Long id) {
        variantService.delete(id);
    }
}
