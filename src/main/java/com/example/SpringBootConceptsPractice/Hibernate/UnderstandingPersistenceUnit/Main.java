package com.example.SpringBootConceptsPractice.Hibernate.UnderstandingPersistenceUnit;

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
//        MyAccount myAccount = new MyAccount();
//        myAccount.setId(101L);
//        myAccount.setAge(30);
//        myAccount.setName("Vivek");
//        em.persist(myAccount);
        List<MyAccount> myAccounts = em.createQuery("select m from MyAccount m").getResultList();
        for (MyAccount account : myAccounts) {
            System.out.println("Account ID: " + account.getId() + ", Name: " + account.getName() + ", Age: " + account.getAge());
        }
        em.getTransaction().commit();
        em.close();
    }
}
