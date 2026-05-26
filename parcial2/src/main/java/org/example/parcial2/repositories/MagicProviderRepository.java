package org.example.parcial2.repositories;

import org.example.parcial2.domain.entities.MagicProvider;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MagicProviderRepository extends JpaRepository<MagicProvider, Long> {
    boolean existsByNameIgnoreCase(String name);
}