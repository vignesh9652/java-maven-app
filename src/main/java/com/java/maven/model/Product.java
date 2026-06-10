package com.java.maven.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Builder
@NoArgsConstructor
@Data
@AllArgsConstructor
public class Product {
    private  int id;
    private  String name;
    private int maxRetailPrice;
    private int discountPercentage;
}
