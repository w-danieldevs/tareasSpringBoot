package com.example.tareas.repository;

import java.util.Optional;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.tareas.model.EstadoPrioridad;
import com.example.tareas.model.EstadoTarea;
import com.example.tareas.model.TareaEntity;

@Repository
public interface TareaRepository extends JpaRepository<TareaEntity, Long>  {

    Optional<TareaEntity> findByTitulo(String itulo);
    List<TareaEntity> findByEstado(EstadoTarea estado);

    List<TareaEntity> findByEstadoP(EstadoPrioridad prioridad);

    List<TareaEntity> findByTituloContainingIgnoreCase(String titulo);
}
