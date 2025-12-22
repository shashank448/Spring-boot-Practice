package com.example.SpringBootConceptsPractice.Hibernate.ColumnTransformers;

import jakarta.persistence.*;
import org.hibernate.annotations.ColumnTransformer;
import org.hibernate.annotations.Formula;

@Entity
@Table(name="foodItems")
public class FoodItem {
    @Id
    @GeneratedValue
    private Long id;

    private String name;
    private float rating;
    @Column(name="priceInDollars")
    @ColumnTransformer(
            read = "priceInDollars * 80",
            write = "? / 80"
    )
    private double priceInRupees;

    @Formula("(select avg(f.rating) from foodItems f)")
    private float avgRating;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public float getRating() {
        return rating;
    }

    public void setRating(float rating) {
        this.rating = rating;
    }

    public double getPriceInRupees() {
        return priceInRupees;
    }

    public void setPriceInRupees(double priceInRupees) {
        this.priceInRupees = priceInRupees;
    }

    public float getAvgRating() {
        return avgRating;
    }

    public void setAvgRating(float avgRating) {
        this.avgRating = avgRating;
    }
}
