package org.david.consultas_coches.modelos;

import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@ToString
@AllArgsConstructor
@NoArgsConstructor
//@Builder
@Entity
public class Cliente {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Integer id;
    String nif;
    String nombre;
    String direccion;
    String ciudad;
    String telefono;
    @OneToMany
    List<Coche> coches=new ArrayList<>();
}
