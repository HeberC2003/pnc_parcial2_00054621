package org.example.parcial2.domain.entities;

import jakarta.persistence.*;
import lombok.*;
import org.example.parcial2.domain.entities.ItemType;
import org.example.parcial2.domain.entities.MagicProvider;

import java.math.BigDecimal;

@Entity
@Table(name = "articles")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MagicArticle {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String name;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private ItemType type;

    @Column(nullable = false)
    private BigDecimal price;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "provider_id", nullable = false)
    private MagicProvider provider;
}