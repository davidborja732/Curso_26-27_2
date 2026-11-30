package org.david.Basicos02.EJ2.Modelos;

import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Getter
@Setter
@ToString
@AllArgsConstructor
@NoArgsConstructor
//@Builder
@Entity
public class Categorias {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    String titulo_categoria;

    @OneToMany(mappedBy = "categoria")
    private List<Libros> libros;


}
