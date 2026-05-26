package org.example.parcial2.controllers;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.parcial2.domain.dto.request.ArticleRequestDTO;
import org.example.parcial2.domain.dto.response.GeneralResponse;
import org.example.parcial2.services.impl.MagicArticleServiceImpl;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/artefacts")
@RequiredArgsConstructor
public class ArticleController {

    private final MagicArticleServiceImpl articleService;

    @PostMapping
    public ResponseEntity<GeneralResponse> createArtefact(@Valid @RequestBody ArticleRequestDTO request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(
                GeneralResponse.builder()
                        .message("Artículo creado exitosamente")
                        .data(articleService.create(request))
                        .build()
        );
    }

}