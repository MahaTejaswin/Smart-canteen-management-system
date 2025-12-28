package com.example.demo.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "orders")
public class OrderEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String itemName;
    private int price;

    public OrderEntity() {}

    public OrderEntity(String itemName, int price) {
        this.itemName = itemName;
        this.price = price;
    }

    public Long getId() { return id; }
    public String getItemName() { return itemName; }
    public int getPrice() { return price; }

    public void setId(Long id) { this.id = id; }
    public void setItemName(String itemName) { this.itemName = itemName; }
    public void setPrice(int price) { this.price = price; }
}
