package org.example.entities.CP3;

import lombok.*;

@Getter
@Setter
@ToString
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class Libro {
    private String titulo;
    private String autor;
    private int paginas;
    private Double precio;
}
