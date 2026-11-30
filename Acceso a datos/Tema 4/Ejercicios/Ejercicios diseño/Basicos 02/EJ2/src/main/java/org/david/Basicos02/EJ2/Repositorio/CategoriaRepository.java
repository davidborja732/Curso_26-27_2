package org.david.Basicos02.EJ2.Repositorio;

import org.david.Basicos02.EJ2.Modelos.Categorias;
import org.david.Basicos02.EJ2.Modelos.Libros;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CategoriaRepository extends JpaRepository<Categorias,Integer> {
}
