package ma.enset.products_app.controllers;


import ma.enset.products_app.dto.ProductDTO;
import ma.enset.products_app.entities.Product;
import ma.enset.products_app.repositories.ProductRepository;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {

    private final ProductRepository productRepository;

    public ProductController(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    // =========================
    // MAPPING ENTITY -> DTO
    // =========================
    private ProductDTO toDTO(Product p) {
        return new ProductDTO(
                p.getId(),
                p.getName(),
                p.getPrice(),
                p.getQuantity()
        );
    }

    // =========================
    // GET ALL
    // =========================
    @GetMapping
    public List<ProductDTO> getAll() {
        return productRepository.findAll()
                .stream()
                .map(this::toDTO)
                .toList();
    }

    // =========================
    // GET BY ID
    // =========================
    @GetMapping("/{id}")
    public ProductDTO getById(@PathVariable Long id) {
        return productRepository.findById(id)
                .map(this::toDTO)
                .orElse(null);
    }

    // =========================
    // SEARCH (IMPORTANT BONUS EXAM)
    // =========================
    @GetMapping("/search")
    public List<ProductDTO> search(@RequestParam String keyword) {
        return productRepository.findByNameContains(keyword)
                .stream()
                .map(this::toDTO)
                .toList();
    }

    // =========================
    // POST (CREATE)
    // =========================
    @PostMapping
    public Product save(@Valid @RequestBody Product product) {
        return productRepository.save(product);
    }

    // =========================
    // PUT (UPDATE)
    // =========================
    @PutMapping("/{id}")
    public Product update(@PathVariable Long id,
                          @Valid @RequestBody Product product) {
        product.setId(id);
        return productRepository.save(product);
    }

    // =========================
    // DELETE
    // =========================
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        productRepository.deleteById(id);
    }
}