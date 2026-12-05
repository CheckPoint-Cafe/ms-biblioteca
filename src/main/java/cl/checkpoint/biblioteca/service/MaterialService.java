package cl.checkpoint.biblioteca.service;

import cl.checkpoint.biblioteca.model.Material;
import cl.checkpoint.biblioteca.repository.MaterialRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@Transactional
public class MaterialService {
    private final MaterialRepository repo;

    public MaterialService(MaterialRepository repo) {
        this.repo = repo;
    }

    /** Lista todo, o filtra por disponibilidad y/o tipo si se reciben los parametros. */
    @Transactional(readOnly = true)
    public List<Material> listar(Boolean disponible, String tipo) {
        if (disponible != null && tipo != null) {
            return repo.findByTipoIgnoreCase(tipo).stream().filter(m -> disponible.equals(m.getDisponible())).toList();
        }
        if (disponible != null) {
            return repo.findByDisponible(disponible);
        }
        if (tipo != null) {
            return repo.findByTipoIgnoreCase(tipo);
        }
        return repo.findAll();
    }

    @Transactional(readOnly = true)
    public Material obtener(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Material " + id + " no encontrado"));
    }

    public Material crear(Material item) {
        if (item.getDisponible() == null) {
            item.setDisponible(true);
        }
        return repo.save(item);
    }

    /** PUT: reemplaza titulo y tipo; la disponibilidad se conserva si no se envia. */
    public Material actualizar(Long id, Material item) {
        Material actual = obtener(id);
        actual.setTitulo(item.getTitulo());
        actual.setTipo(item.getTipo());
        if (item.getDisponible() != null) {
            actual.setDisponible(item.getDisponible());
        }
        return repo.save(actual);
    }

    public void eliminar(Long id) {
        repo.delete(obtener(id));
    }

    public Material prestar(Long id) {
        Material m = obtener(id);
        if (!Boolean.TRUE.equals(m.getDisponible())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Material no disponible");
        }
        m.setDisponible(false);
        return repo.save(m);
    }

    public Material devolver(Long id) {
        Material m = obtener(id);
        if (Boolean.TRUE.equals(m.getDisponible())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "El material no estaba prestado");
        }
        m.setDisponible(true);
        return repo.save(m);
    }
}
