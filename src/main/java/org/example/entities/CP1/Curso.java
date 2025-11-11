package org.example.entities.CP1;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Curso {
    private Long id;
    private String nombre;
    private String descripcion;

    @Override
    public String toString() {
        return this.getNombre();
    }
}
