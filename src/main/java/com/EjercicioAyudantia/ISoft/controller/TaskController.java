package com.EjercicioAyudantia.ISoft.controller;

import com.EjercicioAyudantia.ISoft.model.Task;
import com.EjercicioAyudantia.ISoft.service.TaskService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/task")
public class TaskController {
    TaskService taskService;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    @PostMapping
    public ResponseEntity<Task> crearTask(@RequestBody Task task){

        Task creada = taskService.crearTask(task);

        return ResponseEntity.status(HttpStatus.CREATED).body(creada);

    }

    @GetMapping
    public ResponseEntity<List<Task>> obtenerTask(

            @RequestParam(required = false)// false porque puede ser null
            String prioridad,

            @RequestParam(required = false)
            String titulo,

            @RequestParam(required = false)
            String fechaLimite
    ){

        List<Task> filtradas = taskService.filtrarTask(prioridad, titulo, fechaLimite);

        return ResponseEntity.ok(filtradas);

    }

    @PatchMapping("/{id}/complete")
    public ResponseEntity<Task> completarTarea(
            @PathVariable Long id
    ) {

            Task task =
                taskService.completarTask(id);

        if (task == null) {

            return ResponseEntity
                    .notFound()
                    .build();
        }

        return ResponseEntity.ok(task);
    }

    @PatchMapping("/{id}/alta")
    public ResponseEntity<Task> prioridad(
            @PathVariable Long id
    ) {

        Task task =
                taskService.cambiarPrioridad(id);

        if (task == null) {

            return ResponseEntity
                    .notFound()
                    .build();
        }

        return ResponseEntity.ok(task);
    }
}
