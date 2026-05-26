package org.example.parcial2.domain.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;
import lombok.Data;
import org.example.parcial2.domain.entities.ItemType;

@Data
@Builder
public class ProviderRequestDTO {

    @NotBlank(message = "El nombre del proveedor no puede estar vacío.")
    private String name;

    @NotNull(message = "El tipo de proveedor es obligatorio (POCION, ARMA, ARMADURA).")
    private ItemType type;

    @NotNull(message = "Debe especificar si el proveedor está activo o inactivo.")
    private Boolean active;
}