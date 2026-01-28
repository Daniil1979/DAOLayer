package com.example.daolayer.config;

import com.example.daolayer.entity.Customer;
import com.example.daolayer.entity.Order;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;

@Component
public class DataLoader {

    @PersistenceContext
    private EntityManager entityManager;

    @EventListener(ApplicationReadyEvent.class)
    @Transactional
    public void loadTestData() {
        Customer c1 = new Customer("Alexey", "Ivanov", 30, "+79001112233");
        Customer c2 = new Customer("Alexey", "Petrov", 25, "+79004445566");
        Customer c3 = new Customer("Ivan", "Sidorov", 35, "+79008889900");

        entityManager.persist(c1);
        entityManager.persist(c2);
        entityManager.persist(c3);

        entityManager.persist(new Order(LocalDate.of(2026, 1, 10), "Ноутбук", new BigDecimal("75000.00"), c1));
        entityManager.persist(new Order(LocalDate.of(2026, 1, 11), "Мышка", new BigDecimal("1500.00"), c2));
        entityManager.persist(new Order(LocalDate.of(2026, 1, 12), "Клавиатура", new BigDecimal("3000.00"), c3));
    }
}