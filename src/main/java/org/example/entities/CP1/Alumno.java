package org.example.entities.CP1;

import lombok.*;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@ToString
@Builder
public class Alumno {
    private String nombre;
    private String apellido;
    private Curso curso;
    private Float nota;
}
