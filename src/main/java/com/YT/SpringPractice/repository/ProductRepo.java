package com.YT.SpringPractice.repository;

import com.YT.SpringPractice.Model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/***
 Developer Name : Tushar Thakur
 Developer Contact : tusharth111@gmail.com
 Created on:  14 2/14/2026 10:37 PM
 Project Name : SpringPractice
 ***/
@Repository
public interface ProductRepo extends JpaRepository<Product ,Integer> {

}
