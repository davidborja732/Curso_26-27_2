package org.david.consultas_coches.modelos;

import jakarta.persistence.*;
import lombok.*;

@Getter
@Setter
@ToString
@AllArgsConstructor
@NoArgsConstructor
//@Builder
@Entity
public class Revision {
    @Id
    String codigo;
    boolean cambio_filtro;
    boolean cambio_aceite;
    double coste;
    @ManyToOne
    @JoinColumn(name = "coche_id")
    Coche coche;

}