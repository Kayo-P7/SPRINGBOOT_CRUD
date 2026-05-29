package com.MERCADO.jpa_for_beginners.repository;

import com.MERCADO.jpa_for_beginners.domain.Product;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.stereotype.Component;

@Component
public class ProductService {

    @PersistenceContext
    private EntityManager entityManager;

    @Transactional
    public void save(Product product) {
        entityManager.persist(product);
    }

    public Product findById(Long id){
        return entityManager.find(Product.class, id);
    }

    @Transactional
    public Product update(Product product){
       return entityManager.merge(product);
    }

    @Transactional
    public void deleteById(Long id){
       Product product = findById(id);
       entityManager.remove(product);
    }
    
}
