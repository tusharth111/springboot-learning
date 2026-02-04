package com.YT.SpringPractice.Model;

import org.springframework.stereotype.Component;

/***
 Developer Name : Tushar Thakur
 Developer Contact : tusharth111@gmail.com
 Created on:  29 1/29/2026 8:57 PM
 Project Name : SpringPractice
 ***/

public class Product {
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





    @Override
    public String toString() {
        return "Product{" +
                "proId=" + proId +
                ", proName='" + proName + '\'' +
                ", Price=" + price +
                '}';
    }
}
