package org.example.parcial2.common.mappers;

import org.example.parcial2.domain.dto.response.ProviderResponseDTO;
import org.example.parcial2.domain.entities.MagicProvider;
import org.springframework.stereotype.Component;

@Component
public class MagicProviderMapper {

    public ProviderResponseDTO toDto(MagicProvider provider) {
        return ProviderResponseDTO.builder()
                .id(provider.getId())
                .name(provider.getName())
                .type(provider.getType())
                .active(provider.getActive())
                .build();
    }
}