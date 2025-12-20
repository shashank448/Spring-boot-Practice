package com.example.SpringBootConceptsPractice.Hibernate.RowTransformationExample;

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
        Account account = em.find(Account.class, 1L);

        em.getTransaction().commit();
        em.close();
        /*

        Output of this code :
        Hibernate:
            select
                a1_0.id,
                a1_0.age,
                a1_0.name
            from
                my_accounts a1_0
            where
                a1_0.id=?
        setId() invoked
        setAge() invoked
        setName() invoked
        getId() invoked
        getAge() invoked
        getName() invoked


        The setters and getters are invoked because of the row transformer we have defined in the Account entity class.
        The setters are invoked when the entity is being populated with data from the database.
        The getters are also being invoked at the end because dirty checking takes place to check if any field has been modified.
        * */
    }
}
