package org.david.Basicos02.EJ2;

import org.david.Basicos02.EJ2.Modelos.Categorias;
import org.david.Basicos02.EJ2.Modelos.Libros;
import org.david.Basicos02.EJ2.Repositorio.CategoriaRepository;
import org.david.Basicos02.EJ2.Repositorio.LibroRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class Ej2Application implements CommandLineRunner {
	@Autowired
	private CategoriaRepository categoriaRepository;
	@Autowired
	private LibroRepository libroRepository;
	@Override
	public void run(String... args) throws Exception {
		/*Categorias categorias = new Categorias();
		categorias.setTitulo_categoria("Magia");
		categoriaRepository.save(categorias);
		Libros libro1 = new Libros();
		libro1.setTitulo("Harry Potter");
		libro1.setAutor("JK Rowling");
		libro1.setAnio_lanzamiento(1997);
		libro1.setCategoria(categorias);
		libroRepository.save(libro1);*/
		//libroRepository.findAll().forEach(System.out::println);
		categoriaRepository.findAll().forEach(System.out::println);
	}

	public static void main(String[] args) {
		SpringApplication.run(Ej2Application.class, args);
	}

}
