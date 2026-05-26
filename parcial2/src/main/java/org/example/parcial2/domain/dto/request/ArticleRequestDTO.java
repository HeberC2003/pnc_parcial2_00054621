package org.example.parcial2.domain.dto.request;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;
import lombok.Data;
import org.example.parcial2.domain.entities.ItemType;
import java.math.BigDecimal;

@Data
@Builder
public class ArticleRequestDTO {

    @NotBlank(message = "El nombre del artículo no puede estar vacío.")
    private String name;

    @NotNull(message = "El tipo de artículo es obligatorio.")
    private ItemType type;

    @NotNull(message = "El precio es obligatorio.")
    @DecimalMin(value = "0.01", message = "El precio debe ser estrictamente mayor a cero.")
    private BigDecimal price;

    @NotNull(message = "El ID del proveedor es obligatorio.")
    private Long providerId;
}