package com.example.potionShop.models;

import jakarta.persistence.*;

@Entity
public class Potion {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(name = "name")
    private String name;

    @Column(name = "type")
    private String type;

    @Column(name = "potency")
    private int potency;

    public Potion() {
    }

    public Potion(String name, String type, int potency) {
        this.id = id;
        this.name = name;
        this.type = type;
        this.potency = potency;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public int getPotency() {
        return potency;
    }

    public void setPotency(int potency) {
        this.potency = potency;
    }
}
