package com.example.SpringBootConceptsPractice.Hibernate.DetachAndManaged;


import com.example.SpringBootConceptsPractice.Hibernate.UnderstandingPersistenceUnit.MyAccount;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

import java.util.List;

public class Main2 {
    public static void main(String[] args) {
        // use JPA
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("MyPersistenceUnit");
        EntityManager em = emf.createEntityManager();
        em.getTransaction().begin();

        MyAccount m = em.find(MyAccount.class, 101);    // Currently it is in managed state


        em.remove(m); // Now it is marked for removal and this will be deleted from DB on commit
        em.persist(m); // Now it is back to managed state and the delete is cancelled

        em.getTransaction().commit();
        em.close();
    }
}
