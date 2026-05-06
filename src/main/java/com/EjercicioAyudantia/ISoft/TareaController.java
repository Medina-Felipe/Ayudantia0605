package com.EjercicioAyudantia.ISoft;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

public class TareaController {
    private final List<Tarea> tareas = new ArrayList<>();
    private final AtomicLong idCounter = new AtomicLong();

    @PostMapping
    public ResponseEntity<Tarea> crearTarea(@RequestBody Tarea nuevaTarea) {
        nuevaTarea.setId(idCounter.incrementAndGet());
        
        nuevaTarea.setCompletada(false);
        tareas.add(nuevaTarea);

        nuevaTarea.setCompletada(false);

        return ResponseEntity.status(HttpStatus.CREATED).body(nuevaTarea);
    }
}
