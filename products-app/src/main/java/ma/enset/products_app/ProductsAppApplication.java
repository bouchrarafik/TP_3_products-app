package ma.enset.products_app;

import ma.enset.products_app.entities.Product;
import ma.enset.products_app.repositories.ProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class ProductsAppApplication {

	public static void main(String[] args) {
		SpringApplication.run(ProductsAppApplication.class, args);
	}

	@Bean
	CommandLineRunner start(ProductRepository productRepository) {
		return args -> {

			productRepository.save(new Product(null, "PC HP", 8000, 5));
			productRepository.save(new Product(null, "Imprimante", 1200, 2));
			productRepository.save(new Product(null, "Smartphone", 3000, 10));

			productRepository.findAll().forEach(p -> {
				System.out.println(p.getName() + " -> " + p.getPrice());
			});

		};
	}
}
