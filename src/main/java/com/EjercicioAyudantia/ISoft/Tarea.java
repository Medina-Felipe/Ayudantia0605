package com.EjercicioAyudantia.ISoft;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder

public class Tarea {
    private int id;
    private String titulo;
    private String prioridad;
    private String fechaLimite;
    private boolean completada;
}
