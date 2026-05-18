package com.example.session04_ex04.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class ProductResponse {
    private String productId;
    private String name;
    private String category;
    private Double price;
    private Integer quantity;
}