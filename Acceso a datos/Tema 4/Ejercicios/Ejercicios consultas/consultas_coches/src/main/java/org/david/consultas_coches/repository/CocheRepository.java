package org.david.consultas_coches.repository;

import org.david.consultas_coches.modelos.Cliente;
import org.david.consultas_coches.modelos.Coche;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CocheRepository extends JpaRepository<Coche,String> {
}
