package ma.enset.products_app.controllers;


import ma.enset.products_app.entities.Product;
import ma.enset.products_app.repositories.ProductRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

    @Controller
    public class ProductViewController {

        private final ProductRepository productRepository;

        public ProductViewController(ProductRepository productRepository) {
            this.productRepository = productRepository;
        }

        @GetMapping("/products-view")
        public String showProducts(Model model) {
            model.addAttribute("products", productRepository.findAll());
            model.addAttribute("product", new Product());
            return "products";
        }

        @PostMapping("/products-view/save")
        public String saveProduct(@ModelAttribute Product product) {
            productRepository.save(product);
            return "redirect:/products-view";
        }

        @GetMapping("/products-view/delete/{id}")
        public String deleteProduct(@PathVariable Long id) {
            productRepository.deleteById(id);
            return "redirect:/products-view";
        }
    }

