package com.EjercicioAyudantia.ISoft.model;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder

public class Task {
    private Long id;
    private String titulo;
    private String prioridad;
    private String fechaLimite;
    private Boolean completada;
}
