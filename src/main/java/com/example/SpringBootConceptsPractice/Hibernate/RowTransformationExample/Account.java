package com.example.SpringBootConceptsPractice.Hibernate.RowTransformationExample;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "my_accounts")// It instructs Hibernate to create a table for this class or map it to a table .
public class Account {

    private Long id;
    private String name;
    private int age;
    @Id
    @GeneratedValue
    public Long getId() {
        System.out.println("getId() invoked");
        return id;
    }

    public void setId(Long id) {
        System.out.println("setId() invoked");
        this.id = id;
    }

    public String getName() {
        System.out.println("getName() invoked");
        return name;
    }

    public void setName(String name) {
        System.out.println("setName() invoked");
        this.name = name;
    }

    public int getAge() {
        System.out.println("getAge() invoked");
        return age;
    }

    public void setAge(int age) {
        System.out.println("setAge() invoked");
        this.age = age;
    }
}
