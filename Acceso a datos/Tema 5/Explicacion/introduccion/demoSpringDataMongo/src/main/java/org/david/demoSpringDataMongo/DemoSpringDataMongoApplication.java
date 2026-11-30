package org.david.demoSpringDataMongo;

import org.david.demoSpringDataMongo.Modelos.Producto;
import org.david.demoSpringDataMongo.Repositorio.ProductoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.List;
import java.util.Optional;

@SpringBootApplication
public class DemoSpringDataMongoApplication implements CommandLineRunner {
	@Autowired
	private  ProductoRepository productoRepository;
	@Override
	public void run(String... args) throws Exception {
		//Producto producto = Producto.builder().sku("dhfjsdgsbhj").nombre("Coche Juguete").categoria("Juguetes").precio(12.00).stock(3).build();
		//productoRepository.save(producto);
		List<Producto> productos = productoRepository.findAll();
		productos.stream().forEach(System.out::println);
		//update
		Optional<Producto> producto = productoRepository.findById("6b0726ac5251206fd254f730");
		System.out.println(producto);

	}

	public static void main(String[] args) {
		SpringApplication.run(DemoSpringDataMongoApplication.class, args);
	}

}
