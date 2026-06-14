package ma.enset.products_app.dto;


import lombok.*;

    @Data
    @AllArgsConstructor
    @NoArgsConstructor
    public class ProductDTO {

        private Long id;
        private String name;
        private double price;
        private int quantity;
    }

