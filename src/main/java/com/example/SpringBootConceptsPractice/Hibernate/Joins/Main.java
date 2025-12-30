package com.example.SpringBootConceptsPractice.Hibernate.Joins;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("MyPersistenceUnit");
        EntityManager em = emf.createEntityManager();
        em.getTransaction().begin();

        Item item = new Item();
        item.setName("Laptop");
        List<Image> images = item.getImages();
        Image img1 = new Image();
        img1.setImageUrl("image1.jpg");
        img1.setItem(item);
        images.add(img1);
        Image img2 = new Image();
        img2.setImageUrl("image2.jpg");
        img2.setItem(item);
        images.add(img2);
        em.persist(item);

        em.getTransaction().commit();
        em.close();
    }
}
