package com.example.SpringBootConceptsPractice.Hibernate.DetachAndManaged;


import com.example.SpringBootConceptsPractice.Hibernate.UnderstandingPersistenceUnit.MyAccount;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        // use JPA
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("MyPersistenceUnit");
        EntityManager em = emf.createEntityManager();
        em.getTransaction().begin();

        MyAccount m = em.find(MyAccount.class, 101);    // Currently it is in managed state
        em.detach(m);  // Now it is in detached state
        m.setAge(45);  // This change will not be tracked by Hibernate
        em.merge(m); // Now it is back to managed state


        em.getTransaction().commit();
        em.close();
    }
}
