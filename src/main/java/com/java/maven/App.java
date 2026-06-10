package com.java.maven;

import com.java.maven.model.Product;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
        Product product1 = Product.builder()
                .id(1)
                .name("Phone")
                .maxRetailPrice(1234)
                .discountPercentage(15)
                .build();
        System.out.println(product1);
        System.out.println( "Hello World!" );
    }
}
