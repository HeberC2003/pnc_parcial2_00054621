package org.example.parcial2.domain.dto.response;

import lombok.Builder;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@Builder
public class GeneralResponse {
    private String message;
    private Object data;
}