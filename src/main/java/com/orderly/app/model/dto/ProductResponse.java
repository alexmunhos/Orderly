package com.orderly.app.model.dto;

import lombok.*;
import java.math.BigDecimal;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProductResponse {
    private UUID id;
    private String name;
    private String description;
    private String category;
    private BigDecimal price;
    private boolean available;
    private Integer preparationTime;
}