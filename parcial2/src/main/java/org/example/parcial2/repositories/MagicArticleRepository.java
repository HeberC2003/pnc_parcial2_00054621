package org.example.parcial2.repositories;

import org.example.parcial2.domain.entities.MagicArticle;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MagicArticleRepository extends JpaRepository<MagicArticle, Long> {
    boolean existsByNameIgnoreCase(String name);

    boolean existsByProviderId(Long providerId);
}