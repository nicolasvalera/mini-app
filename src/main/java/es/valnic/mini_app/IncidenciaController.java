package es.valnic.mini_app;

import jakarta.validation.Valid;
import java.net.URI;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/incidencias")
public class IncidenciaController {

    private final IncidenciaRepository repository;

    public IncidenciaController(IncidenciaRepository repository) {
        this.repository = repository;
    }

    @PostMapping
    public ResponseEntity<Incidencia> crear(@Valid @RequestBody CrearIncidenciaRequest req) {
        Incidencia inc = new Incidencia();
        inc.setTitulo(req.titulo().trim());
        inc.setPrioridad(
                req.prioridad() == null || req.prioridad().isBlank()
                        ? "MEDIA"
                        : req.prioridad().trim()
        );
        Incidencia guardada = repository.save(inc);
        return ResponseEntity
                .created(URI.create("/api/incidencias/" + guardada.getId()))
                .body(guardada);
    }

    @GetMapping
    public List<Incidencia> listar() {
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public Incidencia porId(@PathVariable Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new IncidenciaNoEncontradaException(id));
    }
}