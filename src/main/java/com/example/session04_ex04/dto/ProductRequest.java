package com.example.session04_ex04.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ProductRequest {
    private String name;
    private String category;
    private Double price;
    private Integer quantity;
}