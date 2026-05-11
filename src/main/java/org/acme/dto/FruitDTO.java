package org.acme.dto;

import jakarta.validation.constraints.NotBlank;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public record FruitDTO(Long id, @NotBlank(message = "Name is mandatory") String name, String description,
                       List<StoreFruitPriceDTO> storePrices,
                       Map<String, List<Map<String, Object>>> entities) {
  public FruitDTO {
    if (name == null) {
      throw new IllegalArgumentException("Name is mandatory");
    }

    if (storePrices == null) {
      storePrices = new ArrayList<>();
    }

    if (entities == null) {
      entities = new HashMap<>();
    }
  }
}
