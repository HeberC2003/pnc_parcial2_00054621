package org.example.parcial2.services.impl;

import lombok.RequiredArgsConstructor;
import org.example.parcial2.common.mappers.MagicProviderMapper;
import org.example.parcial2.domain.dto.request.ProviderRequestDTO;
import org.example.parcial2.domain.dto.response.ProviderResponseDTO;
import org.example.parcial2.domain.entities.MagicProvider;
import org.example.parcial2.exceptions.ConflictException;
import org.example.parcial2.exceptions.ResourceNotFoundException;
import org.example.parcial2.repositories.MagicArticleRepository;
import org.example.parcial2.repositories.MagicProviderRepository;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class MagicProviderServiceImpl {

    private final MagicProviderRepository providerRepository;
    private final MagicArticleRepository articleRepository;
    private final MagicProviderMapper providerMapper; // 1. Inyección del mapper

    public ProviderResponseDTO create(ProviderRequestDTO request) {
        if (providerRepository.existsByNameIgnoreCase(request.getName())) {
            throw new ConflictException("Ya existe un proveedor con el nombre: " + request.getName());
        }

        MagicProvider provider = MagicProvider.builder()
                .name(request.getName())
                .type(request.getType())
                .active(request.getActive())
                .build();

        MagicProvider savedProvider = providerRepository.save(provider);

        return providerMapper.toDto(savedProvider);
    }

    public void delete(Long id) {
        MagicProvider provider = providerRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Proveedor no encontrado"));

        if (articleRepository.existsByProviderId(id)) {
            throw new ConflictException("No se puede eliminar el proveedor porque tiene artículos asociados.");
        }

        providerRepository.delete(provider);
    }
}