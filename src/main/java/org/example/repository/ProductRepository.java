package org.example.repository;

import jakarta.persistence.EntityManager;
import org.example.Product;
import org.example.repository.impl.GenericRepositoryImpl;

public class ProductRepository extends GenericRepositoryImpl<Product, Long> {
    public ProductRepository(EntityManager em) {
        super(em, Product.class);
    }
}