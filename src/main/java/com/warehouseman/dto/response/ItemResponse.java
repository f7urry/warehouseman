package com.warehouseman.dto.response;

import java.util.List;

public record ItemResponse(Long id, String name, String description, List<VariantResponse> variants) {
}
