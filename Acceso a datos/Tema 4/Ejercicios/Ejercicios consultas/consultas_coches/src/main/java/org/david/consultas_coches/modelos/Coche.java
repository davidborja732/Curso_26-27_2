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
public class Coche {
    @Id
    String matricula;
    String marca;
    String modelo;
    String color;
    int precio;
    @ManyToOne
            @JoinColumn(name = "cliente_id")
    Cliente cliente;
    @OneToMany(mappedBy = "coche")
    private List<Revision> revisiones=new ArrayList<>();
}
