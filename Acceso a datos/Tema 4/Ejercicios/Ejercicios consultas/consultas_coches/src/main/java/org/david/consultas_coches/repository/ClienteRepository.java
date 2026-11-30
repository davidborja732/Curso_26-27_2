package org.david.consultas_coches.repository;

import org.david.consultas_coches.modelos.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ClienteRepository extends JpaRepository<Cliente,Integer> {
    public List<Cliente> findByCochesColor(String color);
}
