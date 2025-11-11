package org.example.entities.CP2;

import lombok.*;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class Producto {
    private String nombre;
    private Double precio;
    private Categoria categoria;
    private int stock;
}
