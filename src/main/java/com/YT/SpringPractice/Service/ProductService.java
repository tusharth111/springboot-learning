package com.YT.SpringPractice.Service;

import com.YT.SpringPractice.Model.Product;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/***
 Developer Name : Tushar Thakur
 Developer Contact : tusharth111@gmail.com
 Created on:  29 1/29/2026 9:05 PM
 Project Name : SpringPractice
 ***/
@Service
public class ProductService {
    List<Product> products = new ArrayList<>(Arrays.asList(
            new Product(101,"iPhone",55000),
            new Product(102,"GamingPC",100000)));

    public List<Product> getProducts(){
        return products;
    }

    public Product getProductById(int prodId) {
        return products.stream()
        .filter(p -> p.getProId() == prodId)
        .findFirst().orElse(new Product(100,"No item",0));
        //stream Api to apply the filter on the  list and get the id
    }
    public void addProduct(Product prod){
        products.add(prod);
    }

    public void updateProduct(Product prod) {
        int index =0;
        for(int i =0;i<products.size();i++){
            if(products.get(i).getProId() == prod.getProId())
                index = i;
        }
        products.set(index,prod);
    }

    public void deleteProd(int prodId) {
        int index =0;
        for(int i =0;i<products.size();i++){
            if(products.get(i).getProId() == prodId)
                index = i;
        }
        products.remove(index);

    }
}
