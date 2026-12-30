package com.raghu.shop.entity;


import jakarta.persistence.*;

@Entity
@Table(name="products")
public class Product {

    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    private Long id;
    private String name;
    private int price;
    private int stock;



    public Long getId(){
        return id;
    }
    public String getName(){
        return name;
    }
    public int getPrice(){
        return price;
    }
    public int getStock(){
        return stock;
    }

    public void setName(String  name){
        this.name = name;
    }
    public void setPrice(int  price){
        this.price = price;
    }
    public void setStock(int stock){
        this.stock = stock;
    }
}
