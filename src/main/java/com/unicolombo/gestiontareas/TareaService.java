package com.unicolombo.gestiontareas;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TareaService {

    @Autowired
    private TareaRepository repository;

    public List<Tarea> listar() {
        return repository.findAll();
    }

    public Tarea buscarPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Tarea no encontrada con id: " + id
                ));
    }

    public Tarea crear(Tarea tarea) {
        return repository.save(tarea);
    }

    public Tarea actualizar(Long id, Tarea tarea) {

        Tarea tareaExistente = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Tarea no encontrada con id: " + id
                ));

        // 🔴 REGLA DE NEGOCIO CORRECTA
        if (tareaExistente.getEstado() == EstadoTarea.PENDIENTE &&
                tarea.getEstado() == EstadoTarea.COMPLETADA) {

            throw new BusinessException(
                    "No se puede pasar de PENDIENTE a COMPLETADA. Debe pasar por EN_PROCESO"
            );
        }

        tareaExistente.setTitulo(tarea.getTitulo());
        tareaExistente.setDescripcion(tarea.getDescripcion());
        tareaExistente.setEstado(tarea.getEstado());

        return repository.save(tareaExistente);
    }

    public void eliminar(Long id) {
        Tarea tarea = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Tarea no encontrada con id: " + id
                ));

        repository.delete(tarea);
    }
}