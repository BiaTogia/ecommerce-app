package com.ecommerce.project.payload;


import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.Entity;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProductDTO {
    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    private Long productId;

    private String productName;
    private String image;
    private Integer quantity;
    private Double price;
    private Double discount;
    private String description;

    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    private Double specialPrice;
}