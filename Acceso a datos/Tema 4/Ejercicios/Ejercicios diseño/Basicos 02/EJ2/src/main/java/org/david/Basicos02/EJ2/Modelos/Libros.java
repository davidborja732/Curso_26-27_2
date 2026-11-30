package org.david.Basicos02.EJ2.Modelos;

import jakarta.persistence.*;
import lombok.*;

@Getter
@Setter
@ToString
@AllArgsConstructor
@NoArgsConstructor
//@Builder
@Entity
public class Libros {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    String titulo;
    String autor;
    Integer anio_lanzamiento;

    @ManyToOne(optional = false)
            @JoinColumn(name = "categoria_id",nullable = false)
    Categorias categoria;
    //helper

}
