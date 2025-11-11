package org.example.entities.CP4;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Departamento {
    private String nombre;
    private String descripcion;
    private String ubicacion;
    private String telefono;
    private String email;

    @Override
    public String toString() {
        return getNombre();
    }
}
