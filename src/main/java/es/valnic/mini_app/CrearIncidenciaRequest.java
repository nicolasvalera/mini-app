package es.valnic.mini_app;

import jakarta.validation.constraints.NotBlank;

public record CrearIncidenciaRequest(
        @NotBlank(message = "El título es obligatorio") String titulo,
        String prioridad
) {
}