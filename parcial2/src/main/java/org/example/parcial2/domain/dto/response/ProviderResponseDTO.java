package org.example.parcial2.domain.dto.response;

import lombok.Builder;
import lombok.Data;
import org.example.parcial2.domain.entities.ItemType;

@Data
@Builder
public class ProviderResponseDTO {
    private Long id;
    private String name;
    private ItemType type;
    private Boolean active;
}