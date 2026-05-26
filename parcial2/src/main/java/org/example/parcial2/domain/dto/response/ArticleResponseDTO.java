package org.example.parcial2.domain.dto.response;

import lombok.Builder;
import lombok.Data;
import org.example.parcial2.domain.entities.ItemType;
import java.math.BigDecimal;

@Data
@Builder
public class ArticleResponseDTO {
    private Long id;
    private String name;
    private ItemType type;
    private BigDecimal price;
    private ProviderResponseDTO provider;
}