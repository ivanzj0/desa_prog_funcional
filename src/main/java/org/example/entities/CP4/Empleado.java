package org.example.entities.CP4;

import lombok.*;

@Getter
@Setter
@Builder
@ToString
@NoArgsConstructor
@AllArgsConstructor
public class Empleado {
    private String nombre;
    private String apellido;
    private Departamento departamento;
    private Double salario;
    private Integer edad;
}
