package org.david.consultas_coches.repository;

import org.david.consultas_coches.modelos.Coche;
import org.david.consultas_coches.modelos.Revision;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RevisionRepository extends JpaRepository<Revision,String> {
}
