package com.plazoleta.common.error;

import com.fasterxml.jackson.annotation.JsonFormat;
import java.time.OffsetDateTime;
import lombok.Builder;

/**
 * Representa el formato estándar de error HTTP compartido.
 *
 * @param code código funcional del error
 * @param message mensaje legible del error
 * @param status estado HTTP asociado
 * @param path ruta de la petición
 * @param timestamp fecha y hora del evento
 */
@Builder
public record ErrorResponse(
        String code,
        String message,
        int status,
        String path,
        @JsonFormat(shape = JsonFormat.Shape.STRING) OffsetDateTime timestamp
) {
}
