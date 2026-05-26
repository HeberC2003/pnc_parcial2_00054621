package org.example.parcial2.common.mappers;

import lombok.RequiredArgsConstructor;
import org.example.parcial2.domain.dto.response.ArticleResponseDTO;
import org.example.parcial2.domain.entities.MagicArticle;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class MagicArticleMapper {

    private final MagicProviderMapper providerMapper;

    public ArticleResponseDTO toDto(MagicArticle article) {
        return ArticleResponseDTO.builder()
                .id(article.getId())
                .name(article.getName())
                .type(article.getType())
                .price(article.getPrice())
                .provider(providerMapper.toDto(article.getProvider())) // Reutilizamos el mapper del proveedor
                .build();
    }
}