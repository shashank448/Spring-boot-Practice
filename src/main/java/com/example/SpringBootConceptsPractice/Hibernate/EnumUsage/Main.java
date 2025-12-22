package com.example.SpringBootConceptsPractice.Hibernate.EnumUsage;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class Main {
    public static void main(String[] args) {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("MyPersistenceUnit");
        EntityManager em = emf.createEntityManager();
        em.getTransaction().begin();

        Vehicle v = new Vehicle();
        v.setName("Car");
        v.setVehicleType(VehicleType.LIGHT);
        em.persist(v);
        em.getTransaction().commit();
        em.close();
    }
}
