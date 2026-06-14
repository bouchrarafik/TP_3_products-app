package ma.enset.products_app.services;

import ma.enset.products_app.entities.Product;
import java.util.List;

public interface ProductService {

    Product save(Product product);

    List<Product> findAll();

    Product findById(Long id);

    void delete(Long id);
}

