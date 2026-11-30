package org.david.Basicos02.EJ2.Controladores;

import org.david.Basicos02.EJ2.Repositorio.CategoriaRepository;
import org.david.Basicos02.EJ2.Repositorio.LibroRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;

@Controller
public class LibroController {
    @Autowired
    private LibroRepository libroRepository;
}
