package org.example.parcial2.services.impl;

import lombok.RequiredArgsConstructor;
import org.example.parcial2.domain.dto.request.ArticleRequestDTO;
import org.example.parcial2.domain.entities.MagicArticle;
import org.example.parcial2.domain.entities.MagicProvider;
import org.example.parcial2.exceptions.ConflictException;
import org.example.parcial2.exceptions.ResourceNotFoundException;
import org.example.parcial2.exceptions.UnprocessableEntityException;
import org.example.parcial2.repositories.MagicArticleRepository;
import org.example.parcial2.repositories.MagicProviderRepository;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class MagicArticleServiceImpl {

    private final MagicArticleRepository articleRepository;
    private final MagicProviderRepository providerRepository;

    public MagicArticle create(ArticleRequestDTO request) {
        if (articleRepository.existsByNameIgnoreCase(request.getName())) {
            throw new ConflictException("Ya existe un artículo con el nombre: " + request.getName());
        }

        MagicProvider provider = providerRepository.findById(request.getProviderId())
                .orElseThrow(() -> new ResourceNotFoundException("Proveedor no encontrado con ID: " + request.getProviderId()));

        if (!provider.getActive()) {
            throw new UnprocessableEntityException("No se puede asignar un proveedor inactivo.");
        }

        if (request.getType() != provider.getType()) {
            throw new UnprocessableEntityException("El tipo de artículo (" + request.getType() +
                    ") no coincide con el tipo del proveedor (" + provider.getType() + ").");
        }

        MagicArticle article = MagicArticle.builder()
                .name(request.getName())
                .type(request.getType())
                .price(request.getPrice())
                .provider(provider)
                .build();

        return articleRepository.save(article);
    }
}