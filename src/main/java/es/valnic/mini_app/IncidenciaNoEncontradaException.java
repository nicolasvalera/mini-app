package es.valnic.mini_app;

public class IncidenciaNoEncontradaException extends RuntimeException {
    public IncidenciaNoEncontradaException(Long id) {
        super("Incidencia no encontrada con id " + id);
    }
}