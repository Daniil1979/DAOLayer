package com.example.daolayer.repository;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class ProductRepository {

    @PersistenceContext
    private EntityManager entityManager;

    public List<String> getProductName(String name) {
        String jpql = """
                SELECT o.productName
                FROM Order o
                JOIN o.customer c
                WHERE LOWER(c.name) = LOWER(:name)
                """;

        TypedQuery<String> query = entityManager.createQuery(jpql, String.class);
        query.setParameter("name", name);
        return query.getResultList();
    }
}