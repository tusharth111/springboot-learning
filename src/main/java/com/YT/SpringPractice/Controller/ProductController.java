package com.YT.SpringPractice.Controller;

import com.YT.SpringPractice.Model.Product;
import com.YT.SpringPractice.Service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/***
 Developer Name : Tushar Thakur
 Developer Contact : tusharth111@gmail.com
 Created on:  29 1/29/2026 8:56 PM
 Project Name : SpringPractice
 ***/
@RestController
public class ProductController
{
    @Autowired
    ProductService service;
    @GetMapping("/products")
    public List<Product> getProducts(){
        return service.getProducts();
    }
    //a function in bean product controller which is used to return the list of the items or products
    @GetMapping("/products/{prodId}")
    public Product getProductByID(@PathVariable int prodId){
        return service.getProductById(prodId);
    }
    @PostMapping("/products")
    public String addProduct(@RequestBody Product prod){
        service.addProduct(prod);
        return " Product Added ";

    }
    @PutMapping("/products")
    public String updateProduct(@RequestBody Product prod){
        service.updateProduct(prod);
        return "Updated";
    }
    @DeleteMapping("/products/{prodId}")
    public String deleteProduct(@PathVariable int prodId){
        service.deleteProd(prodId);
        return "Product is deleted "+prodId;

    }
}
