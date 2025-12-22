package com.example.SpringBootConceptsPractice.Hibernate.ColumnTransformers;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class Main {
    public static void main(String[] args) {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("MyPersistenceUnit");
        EntityManager em = emf.createEntityManager();
        em.getTransaction().begin();

//        FoodItem foodItem = new FoodItem();
//        foodItem.setName("Dosa");
//        foodItem.setRating(4.3f);
//        foodItem.setPriceInRupees(120);
//        em.persist(foodItem);
        FoodItem f = em.find(FoodItem.class, 1L);
        System.out.println(f.getAvgRating());
        em.getTransaction().commit();
        em.close();
    }
}
