package com.EjercicioAyudantia.ISoft.service;

import com.EjercicioAyudantia.ISoft.model.Task;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.Collectors;

@Service
public class TaskService {

    AtomicLong atomicLong = new AtomicLong();

    ArrayList<Task> tasks = new ArrayList<>();

    public Task crearTask(Task nuevoTask){
        nuevoTask.setId(atomicLong.incrementAndGet());
        nuevoTask.setCompletada(false);
        tasks.add(nuevoTask);
        return nuevoTask;
    }

    public ArrayList<Task> filtrarTask(String prioridad, String titulo, String fechaLimite){

        return tasks.stream().filter(t -> prioridad==null ||  t.getPrioridad() != null && t.getPrioridad().equalsIgnoreCase(prioridad))
                .filter(t -> titulo == null || t.getTitulo() != null && t.getTitulo().equalsIgnoreCase(titulo) )
                .filter(t -> fechaLimite == null || t.getFechaLimite() != null && t.getFechaLimite().equalsIgnoreCase(fechaLimite))
                .collect(Collectors.toCollection(ArrayList::new));
    }

    public Task completarTask(Long id) {

        for (Task task : tasks) {

            if (task.getId().equals(id)) {

                task.setCompletada(true);

                return task;
            }
        }

        return null;
    }


    public Task cambiarPrioridad(Long id) {

        for (Task task : tasks) {
            if (task.getId().equals(id)) {
                task.setPrioridad("Alta");
                return task;
            }
        }

        return null;
    }
}
