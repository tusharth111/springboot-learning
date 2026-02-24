package com.YT.SpringPractice.Model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

/***
 Developer Name : Tushar Thakur
 Developer Contact : tusharth111@gmail.com
 Created on:  29 1/29/2026 8:57 PM
 Project Name : SpringPractice
 ***/

@Entity
public class Product {
    @Id
    private int proId;
    private String proName;
    private int price;

    public Product() {
    }

    public Product(int proId, String proName, int price) {
        this.proId = proId;
        this.proName = proName;
        this.price = price;
    }

    public String getProName() {
        return proName;
    }

    public int getPrice() {
        return price;
    }

    public int getProId() {
        return proId;
    }

    public void setProId(int proId) {
        this.proId = proId;
    }

    public void setProName(String proName) {
        this.proName = proName;
    }

    public void setPrice(int price) {
        this.price = price;
    }
    @Override
    public String toString() {
        return "Product{" +
                "proId=" + proId +
                ", proName='" + proName + '\'' +
                ", Price=" + price +
                '}';
    }
}
