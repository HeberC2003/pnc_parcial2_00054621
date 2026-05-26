package org.example.parcial2.controllers;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.parcial2.domain.dto.request.ProviderRequestDTO;
import org.example.parcial2.domain.dto.response.GeneralResponse;
import org.example.parcial2.services.impl.MagicProviderServiceImpl;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/providers") // Ruta principal solicitada en el PDF
@RequiredArgsConstructor
public class ProviderController {

    private final MagicProviderServiceImpl providerService;

    @PostMapping
    public ResponseEntity<GeneralResponse> createProvider(@Valid @RequestBody ProviderRequestDTO request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(
                GeneralResponse.builder()
                        .message("Proveedor creado exitosamente")
                        .data(providerService.create(request))
                        .build()
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<GeneralResponse> deleteProvider(@PathVariable Long id) {
        providerService.delete(id);
        return ResponseEntity.ok(
                GeneralResponse.builder()
                        .message("Proveedor eliminado exitosamente")
                        .data(null)
                        .build()
        );
    }
}